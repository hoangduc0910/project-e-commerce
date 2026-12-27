create DATABASE ecommerce_db;
use ecommerce_db;
-- Bảng user người dùng
CREATE TABLE users(
	id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(150),
    phone VARCHAR(20),
    address VARCHAR(255),
    role_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_users_role FOREIGN KEY (role_id) REFERENCES role(id)
    );
   
-- bảng roles phân loại khách hàng hay admin
CREATE TABLE roles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);
-- bảng categories danh mục sản phẩm
CREATE TABLE categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- bảng product: sản phẩm
CREATE TABLE products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description TEXT,	-- miêu tả
    price DECIMAL(12,2) NOT NULL,	-- decimal(12,2) tối đa 12 chữ số, có 2 chữ số sau dấu thập phân
    quantity INT NOT NULL DEFAULT 0,	-- số lượng tồn kho
    image_url VARCHAR(500),	-- đường dẫn ảnh
    category_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_products_category
        FOREIGN KEY (category_id) REFERENCES categories(id)
        ON DELETE RESTRICT,

    CONSTRAINT chk_product_price CHECK (price >= 0),
    CONSTRAINT chk_product_quantity CHECK (quantity >= 0)
);

-- bảng cart: giỏ hàng
CREATE TABLE carts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_carts_user
        FOREIGN KEY (user_id) REFERENCES users(id)
        ON DELETE CASCADE
) ;

-- bảng cart_item: sản phẩm trong giỏ hàng
CREATE TABLE cart_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cart_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL DEFAULT 1,

    CONSTRAINT fk_cart_items_cart
        FOREIGN KEY (cart_id) REFERENCES carts(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_cart_items_product
        FOREIGN KEY (product_id) REFERENCES products(id)
        ON DELETE RESTRICT,

    CONSTRAINT chk_cart_item_quantity CHECK (quantity > 0),

    CONSTRAINT uq_cart_product UNIQUE (cart_id, product_id)	-- constraint đảm bảo 1 sản phẩm chỉ xuất hiện 1 lần trong giỏ hàng
);

-- bảng order: đơn hàng
CREATE TABLE orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    total_amount DECIMAL(12,2) NOT NULL,	-- tổng tiền đơn hàng
    status VARCHAR(30) NOT NULL DEFAULT 'PENDING',	-- trạng thái đơn hàng
    shipping_address VARCHAR(255) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_orders_user
        FOREIGN KEY (user_id) REFERENCES users(id)
        ON DELETE RESTRICT, -- on delete restrict ko cho xóa bản ghi cha khi có ít nhất 1 bản ghi cha tham chiếu đến(giúp k thể xóa user nếu user đó đang có đơn hàng)

    CONSTRAINT chk_order_amount CHECK (total_amount >= 0)
);

-- bảng order_items: chi tiết sản phẩm trong 1 đơn hàng
CREATE TABLE order_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(12,2) NOT NULL, -- giá tại thời điểm mua(không lấy giá từ product)

    CONSTRAINT fk_order_items_order
        FOREIGN KEY (order_id) REFERENCES orders(id)
        ON DELETE CASCADE,	-- nếu xóa đơn hàng các chi tiết của đơn hàng đó cũng bị xóa theo

    CONSTRAINT fk_order_items_product
        FOREIGN KEY (product_id) REFERENCES products(id)
        ON DELETE RESTRICT, -- Không cho xóa sản phẩm nếu sản phẩm đó đang được tham chiếu trong chi tiết đơn hàng.

    CONSTRAINT chk_order_item_quantity CHECK (quantity > 0), -- số hàng tồn kho không được <0
    CONSTRAINT chk_order_item_price CHECK (unit_price >= 0), -- giá tiền không âm

    INDEX idx_order_item_product (product_id)
);

INSERT INTO roles (name) VALUES
('ADMIN'),
('USER');

INSERT INTO users
(username, email, password, full_name, phone, address)
VALUES
('admin', 'admin@gmail.com', '123456', 'Administrator', '0901234567', 'Ha Noi'),
('user01', 'user01@gmail.com', '123456', 'Nguyen Van An', '0912345678', 'Ha Noi'),
('user02', 'user02@gmail.com', '123456', 'Tran Van Binh', '0923456789', 'Ho Chi Minh'),
('user03', 'user03@gmail.com', '123456', 'Le Thi Hoa', '0934567890', 'Da Nang');

INSERT INTO user_roles (user_id, role_id) VALUES
(1, 1),
(2, 2),
(3, 2),
(4, 2);

INSERT INTO categories (name) VALUES
('Laptop'),
('Smartphone'),
('Tablet'),
('Accessories'),
('Monitor');

INSERT INTO products
(name, description, price, quantity, image_url, category_id)
VALUES
('MacBook Air M2', 'Apple MacBook Air M2 2022', 22000000, 10, 'macbook.jpg', 1),
('Dell Inspiron 15', 'Laptop Dell Inspiron 15', 15000000, 15, 'dell.jpg', 1),
('iPhone 15', 'Apple iPhone 15 128GB', 20000000, 20, 'iphone15.jpg', 2),
('Samsung S24', 'Samsung Galaxy S24', 18000000, 12, 's24.jpg', 2),
('iPad Air', 'Apple iPad Air', 16000000, 8, 'ipad.jpg', 3),
('Wireless Mouse', 'Bluetooth wireless mouse', 350000, 50, 'mouse.jpg', 4),
('Dell Monitor 24', 'Dell 24 inch monitor', 4500000, 10, 'monitor.jpg', 5);

INSERT INTO carts (user_id) VALUES
(2),
(3),
(4);

INSERT INTO cart_items (cart_id, product_id, quantity) VALUES
(1, 1, 1),
(1, 6, 2),
(2, 3, 1),
(2, 4, 1),
(3, 2, 1);

INSERT INTO orders
(user_id, total_amount, status, shipping_address, phone)
VALUES
(2, 22350000, 'PENDING', 'Ha Noi', '0912345678'),
(3, 38000000, 'CONFIRMED', 'Ho Chi Minh', '0923456789'),
(4, 15000000, 'SHIPPING', 'Da Nang', '0934567890');

INSERT INTO order_items
(order_id, product_id, quantity, unit_price)
VALUES
(1, 1, 1, 22000000),
(1, 6, 1, 350000),
(2, 3, 1, 20000000),
(2, 4, 1, 18000000),
(3, 2, 1, 15000000);

