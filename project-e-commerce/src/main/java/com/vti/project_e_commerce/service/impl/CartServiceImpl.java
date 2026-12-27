package com.vti.project_e_commerce.service.impl;

import com.vti.project_e_commerce.dto.*;
import com.vti.project_e_commerce.entity.Cart;
import com.vti.project_e_commerce.entity.CartItem;
import com.vti.project_e_commerce.entity.Product;
import com.vti.project_e_commerce.entity.User;
import com.vti.project_e_commerce.exception.BusinessException;
import com.vti.project_e_commerce.repository.ICartItemRepository;
import com.vti.project_e_commerce.repository.ICartRepository;
import com.vti.project_e_commerce.repository.IProductRepository;
import com.vti.project_e_commerce.repository.IUserRepository;
import com.vti.project_e_commerce.service.ICartService;
import org.springframework.transaction.annotation.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CartServiceImpl implements ICartService {
    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private ICartRepository cartRepository;

    @Autowired
    private IUserRepository userRepository;

    @Autowired
    private IProductRepository productRepository;

    @Autowired
    private ICartItemRepository cartItemRepository;

    @Override
    @Transactional
    public CartItemResponseDTO addToCart(Long userId, AddToCartRequestDTO request) {    //Nếu trả vời entity cartItem sẽ làm lộ cartItem.cart.user.passwword
        //Tìm user thông qua userId
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(404, "Người dùng không tồn tại"));

        //Tìm sản phẩm theo productId
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new BusinessException(404, "Sản phẩm không tồn tại"));

        Cart cart = cartRepository.findByUserId(userId)    //1 user chỉ có 1 giỏ hàng
                .orElseGet(() -> {Cart newCart = new Cart(); //orElseGet() chỉ thực hiện phần tạo Cart khi Optional rỗng.
                    newCart.setUser(user);  //nếu chưa có giỏ hàng tạo giỏ hàng mới
                    return cartRepository.save(newCart);    //lưu giỏ mới và dtb
                });


        //Kiểm tra trong giỏ hàng đã có sản phẩm chưa
        CartItem cartItem = cartItemRepository
                .findByCartIdAndProductId(cart.getId(), product.getId()) //nếu tìm thấy thì chả về cartItem
                .orElse(null);

        if (cartItem != null) {
            // Sản phẩm đã tồn tại trong giỏ hàng
            // Số lluoonwjg mới = số lương cũ trong cart + số lượng user mới request
            cartItem.setQuantity(cartItem.getQuantity() + request.getQuantity());//lấy từ quantity trong request(dto)

        } else {
            // Sản phẩm chưa tồn tại trong giỏ hàng
            cartItem = new CartItem();  //tạo cartItem mới
            cartItem.setCart(cart); //Gắn cartItem vào cart(mỗi cart chỉ thuộc về 1 cart)
            cartItem.setProduct(product);   //Gắn product vào cartItem (mỗi cartItem là 1 product)
            cartItem.setQuantity(request.getQuantity());    //số lương = số lượng request(dto)
        }
        if (cartItem.getQuantity() > product.getQuantity()) {
            throw new BusinessException(400, "Số lượng trong kho không đủ");
        }

        CartItem saved = cartItemRepository.save(cartItem);         //lưu
        return modelMapper.map(saved, CartItemResponseDTO.class);   //chuyển sang DTO hiển thị
    }

    @Override
    @Transactional(readOnly = true)
    public CartResponseDTO getCart(Long userId) {

        // Tìm cart của user
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new BusinessException(404, "Không tìm thấy giỏ hàng"));
        // Lấy toàn bộ CartItem
        List<CartItem> cartItems =
                cartItemRepository.findByCartId(cart.getId());
        // Chuyển CartItem sang DTO
        List<CartItemResponseDTO> itemDTOs = cartItems.stream()
                .map(cartItem ->
                        modelMapper.map(cartItem, CartItemResponseDTO.class))
                .toList();
        // Tính tổng tiền toàn bộ giỏ hàng
        BigDecimal cartTotal = BigDecimal.ZERO;

        // Tính tổng tiền sản phẩm được chọn
        BigDecimal selectedTotal = BigDecimal.ZERO;

        // Tổng số lượng sản phẩm được chọn
        int selectedQuantity = 0;

        // Số dòng sản phẩm được chọn
        int selectedItemCount = 0;

        // Kiểm tra tất cả sản phẩm đã được chọn (kiểm tra có khác rỗng không)
        boolean allSelected = !cartItems.isEmpty();

        for (CartItem cartItem : cartItems) {
            BigDecimal itemTotal = cartItem.getProduct()
                    .getPrice()
                    .multiply(BigDecimal.valueOf(cartItem.getQuantity()));  //multiply: nhân giá với số lương
                                                                            //chuyển số lượng(Integer) sang big decimal
            // Tổng tiền toàn bộ giỏ hàng
            cartTotal = cartTotal.add(itemTotal);   //add: phtuc cộng 2 giá trị decimal
            if (cartItem.isSelected()) {
                selectedTotal = selectedTotal.add(itemTotal);
                selectedQuantity += cartItem.getQuantity(); //số sp được chọn = số sản phẩm được chọn + số sản phẩm
                selectedItemCount++;
            } else {
                allSelected = false;
            }
        }
        // Chuyển thành CartResponseDTO
        CartResponseDTO dto = new CartResponseDTO();
        dto.setCartId(cart.getId());
        dto.setUserId(cart.getUser().getId());
        dto.setItems(itemDTOs);

        dto.setSelectedItemCount(selectedItemCount);
        dto.setSelectedQuantity(selectedQuantity);
        dto.setSelectedTotal(selectedTotal);
        dto.setCartTotal(cartTotal);
        dto.setAllSelected(allSelected);

        return dto;
    }

    @Override
    @Transactional
    public void updateCartItem(Long userId ,Long cartItemId, UpdateCartItemRequestDTO request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(404, "Không tìm thấy người dùng"));
        Cart cart = cartRepository.findByUserId(userId) //tìm cart theo user id đã tìm ở trên
                .orElseThrow(() -> new BusinessException(404, "Không tìm thấy giỏ hàng"));
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new BusinessException(404, "Không có sản phẩm trong giỏ hàng"));
        //Kiểm tra item thuộc về user
        if (!cartItem.getCart().getId().equals(cart.getId())) { //so sánh id của cart mà item thuộc về với id cart của user hiện tại
            throw new BusinessException(404, "Sản phẩm này không thuộc về người dùng");
        }

        //check số lượng sản phẩm trong kho có đủ không
        if (request.getQuantity() > cartItem.getProduct().getQuantity()) {
            throw new BusinessException(400, "Số lượng trong kho không đủ");
        }
        //thay đổi sluong
        cartItem.setQuantity(request.getQuantity());
        //lưu vào dtb
        cartItemRepository.save(cartItem);
    }

    @Override
    @Transactional
    public void deleteCartItem(Long userId, Long cartItemId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(404, "Người dùng không tồn tại"));
        Cart cart = cartRepository.findByUserId(userId) //tìm cart theo user id đã tìm ở trên
                .orElseThrow(() -> new BusinessException(404, "Giỏ hàng không tồn tại"));
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new BusinessException(404, "Không tìm thấy sản phẩm trong giỏ hàng của bạn"));
        if (!cartItem.getCart().getId().equals(cart.getId())) { //so sánh id của cart mà item thuộc về với id cart của user hiện tại
            throw new BusinessException(404, "Không tìm thấy sản phẩm trong giỏ hàng của bạn");
        }
        cartItemRepository.delete(cartItem);
    }

    @Override
    @Transactional  //Với phương thức tự khai báo (JpaRepo không viết sẵn) cần thêm @Transactional
    public void clearCart(Long userId) {
        //tìm user (tồn tại)
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(404, "Người dùng không tồn tại"));
        //xác định giỏ hàng cần xóa sản phẩm
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new BusinessException(404,"Giỏ hàng không tồn tại"));
        //xóa toàn bộ item theo id của giỏ hàng
        cartItemRepository.deleteByCartId(cart.getId());
    }

    @Override
    public void cartItemSelection(Long userId, Long cartItemId, CartItemSelectionRequestDTO request) {

        // Tìm Cart dựa trên userId để xác định giỏ hàng của User
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new BusinessException(404, "Giỏ hàng không tồn tại"));

        // Tìm CartItem theo id và tìm giỏ hàng chứa item đó
        // Đảm bảo item có trong giỏ hàng
        CartItem cartItem = cartItemRepository.findByIdAndCartId(cartItemId, cart.getId())
                .orElseThrow(() -> new BusinessException(404, "Sản phẩm không tồn tại trong giỏ hàng"));

        // Cập nhật trạng thái chọn hoặc bỏ chọn sản phẩm
        cartItem.setSelected(request.isSelected());

        // Lưu trạng thái mới vào database
        cartItemRepository.save(cartItem);
    }

    @Override
    @Transactional
    public CartResponseDTO  selectAllCartItems(Long userId, CartItemSelectionRequestDTO request) {
        // Tìm Cart của User
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new BusinessException(404,"Giỏ hàng không tồn tại"));

        // Lấy toàn bộ CartItem
        List<CartItem> cartItems =
                cartItemRepository.findByCartId(cart.getId());

        // Cập nhật trạng thái selected cho tất cả sản phẩm
        for (CartItem cartItem : cartItems) {
            cartItem.setSelected(request.isSelected());
        }

        // Lưu thay đổi vào database
        cartItemRepository.saveAll(cartItems);

        // Trả về giỏ hàng sau khi cập nhật(hiển thị ngay không cần call api(get cart) nên ko dùng void
        return getCart(userId);
    }
}
