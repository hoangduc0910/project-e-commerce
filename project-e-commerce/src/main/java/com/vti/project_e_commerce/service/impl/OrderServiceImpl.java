package com.vti.project_e_commerce.service.impl;

import com.vti.project_e_commerce.dto.CreateOrderRequestDTO;
import com.vti.project_e_commerce.dto.OrderItemResponseDTO;
import com.vti.project_e_commerce.dto.OrderResponseDTO;
import com.vti.project_e_commerce.dto.UpdateOrderStatusRequestDTO;
import com.vti.project_e_commerce.entity.CartItem;
import com.vti.project_e_commerce.entity.Order;
import com.vti.project_e_commerce.entity.OrderItem;
import com.vti.project_e_commerce.entity.Product;
import com.vti.project_e_commerce.enums.OrderStatus;
import com.vti.project_e_commerce.exception.BusinessException;
import com.vti.project_e_commerce.form.OrderSearchForm;
import com.vti.project_e_commerce.repository.ICartItemRepository;
import com.vti.project_e_commerce.repository.IOrderRepository;
import com.vti.project_e_commerce.service.IOrderService;
import com.vti.project_e_commerce.specification.OrderSpecification;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderServiceImpl implements IOrderService {
    @Autowired
    private IOrderRepository orderRepository;

    @Autowired
    private ICartItemRepository cartItemRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    @Transactional
    public OrderResponseDTO createOrder(Long userId, CreateOrderRequestDTO request) {
        // Lấy các món được chọn
        List<CartItem> cartItems =
                cartItemRepository.findByCartUserIdAndSelectedTrue(userId);
        if (cartItems.isEmpty()) {
            throw new BusinessException(404, "Chưa chọn sản phẩm nào");
        }

        // Tạo đơn hàng
        Order order = new Order();
        order.setUser(cartItems.get(0).getCart().getUser());//
        order.setAddress(request.getAddress());
        order.setPhone(request.getPhone());

        // Chuyển từng món trong giỏ thành món trong đơn
        BigDecimal total = BigDecimal.ZERO;
        for (CartItem cartItem : cartItems) {
            Product product = cartItem.getProduct();
            int quantity = cartItem.getQuantity();
            if (product.getQuantity() < quantity) {
                throw new BusinessException(400,"Không đủ hàng: " + product.getName());
            }
            product.setQuantity(product.getQuantity() - quantity);

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(quantity);
            item.setUnitPrice(product.getPrice());
            order.getOrderItems().add(item);

            total = total.add(product.getPrice().multiply(BigDecimal.valueOf(quantity)));
        }
        order.setTotalAmount(total);

        //Lưu đơn, xoá các món đã đặt khỏi giỏ
        Order saved = orderRepository.save(order);
        cartItemRepository.deleteAll(cartItems);
        return toDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<OrderResponseDTO> findAll(Pageable pageable, OrderSearchForm form) {
        // 1. Ghép các điều kiện lọc
        Specification<Order> where = Specification.allOf(
                OrderSpecification.hasUser(form.getUserId()),
                OrderSpecification.hasStatus(form.getStatus()),
                OrderSpecification.createdFrom(form.getFromDate()),
                OrderSpecification.createdTo(form.getToDate()));

        // 2. Query và đổi sang DTO
        return orderRepository.findAll(where, pageable)
                .map(this::toDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponseDTO getOrder(Long userId, Long orderId) {
        Order order = orderRepository.findByIdAndUserId(orderId, userId)
                .orElseThrow(() -> new BusinessException(404, "Không tìm thấy đơn hàng"));
        return toDTO(order);
    }

    @Override
    @Transactional
    public OrderResponseDTO cancelOrder(Long userId, Long orderId) {
        // Tìm đúng đơn của đúng user
        Order order = orderRepository.findByIdAndUserId(orderId, userId)
                .orElseThrow(() -> new BusinessException(404, "Không tìm thấy đơn hàng"));

        // Chỉ huỷ được đơn đang chờ xác nhận
        if (order.getStatus() != OrderStatus.PENDING) {
            throw new BusinessException(400, "Không thể huỷ đơn ở trạng thái " + order.getStatus());
        }

        // Trả hàng về kho
        for (OrderItem item : order.getOrderItems()) {  //duyệt từng item trong đơn hàng
            Product product = item.getProduct();        //tìm product cho item
            product.setQuantity(product.getQuantity() + item.getQuantity());    //số hàng trong kho cộng số hàng đặt
        }

        // Đổi trạng thái
        order.setStatus(OrderStatus.CANCELLED);

        return toDTO(order);
    }

    @Override
    @Transactional
    public OrderResponseDTO updateStatus(Long orderId, UpdateOrderStatusRequestDTO request) {
        //Tìm đơn hàng
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new BusinessException(404, "Không tìm thấy đơn hàng"));

        //Bước hợp lệ tiếp theo
        OrderStatus next = switch (order.getStatus()) { //switch gống nhiều câu if
                                                        // ->: nếu...thì trả về... : ví dụ nếu đơn hàng đang là PENDING
                                                        // thì next sẽ có gi trị là CONFIRMED
            case PENDING -> OrderStatus.CONFIRMED;
            case CONFIRMED -> OrderStatus.SHIPPING;
            case SHIPPING -> OrderStatus.COMPLETED;
            case COMPLETED, CANCELLED -> null;
        };

        if (request.getStatus() != next) {  //request của admin phải trùng với next(so sánh với next)
            throw new BusinessException(400, "Không thể chuyển từ "
                    + order.getStatus() + " sang " + request.getStatus());
        }

        //Lưu trạng thái mới
        order.setStatus(next);
        //Chạy toDTO rồi trả về dto
        return toDTO(order);
    }

    //Hàm map sang DTO không dùng model mapper
    private OrderResponseDTO toDTO(Order order) {
        OrderResponseDTO dto = new OrderResponseDTO();
        dto.setId(order.getId());
        dto.setStatus(order.getStatus().name());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setAddress(order.getAddress());
        dto.setPhone(order.getPhone());
        dto.setCreatedAt(order.getCreatedAt());
        dto.setItems(order.getOrderItems().stream().map(item -> {
            OrderItemResponseDTO d = new OrderItemResponseDTO();
            d.setProductId(item.getProduct().getId());
            d.setProductName(item.getProduct().getName());
            d.setQuantity(item.getQuantity());
            d.setUnitPrice(item.getUnitPrice());
            return d;
        }).toList());
        return dto;
    }
}
