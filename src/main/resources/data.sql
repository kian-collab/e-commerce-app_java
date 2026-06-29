-- ============================================
--   Seed Data — runs on startup (H2 dev mode)
-- ============================================

-- Categories
INSERT INTO categories (id, name, description) VALUES
(1, 'Electronics',  'Gadgets, laptops, phones and accessories'),
(2, 'Clothing',     'Men, women and kids fashion'),
(3, 'Books',        'Technical, fiction and educational books'),
(4, 'Home & Kitchen','Appliances and home essentials');

-- Products
INSERT INTO products (id, name, description, price, stock_quantity, image_url, category_id) VALUES
(1,  'Laptop Pro 15',       'Intel i7, 16GB RAM, 512GB SSD',            65999.00, 15, '/images/laptop.jpg',    1),
(2,  'Wireless Headphones', 'Noise cancelling, 30hr battery',            4999.00, 40, '/images/headphones.jpg',1),
(3,  'Smartphone X12',      '6.7" AMOLED, 108MP camera, 5G',            34999.00, 25, '/images/phone.jpg',     1),
(4,  'USB-C Hub 7-in-1',    'HDMI, USB 3.0, SD Card, PD Charging',       1499.00, 60, '/images/hub.jpg',       1),
(5,  'Men''s Polo Shirt',   'Cotton blend, available S-XXL',              899.00, 100,'/images/polo.jpg',      2),
(6,  'Running Shoes',       'Lightweight, breathable mesh upper',         2499.00, 50, '/images/shoes.jpg',     2),
(7,  'Spring Boot in Action','Complete guide to Spring Boot 3',           799.00, 30, '/images/book1.jpg',     3),
(8,  'Clean Code',          'A Handbook of Agile Software Craftsmanship', 699.00, 45, '/images/book2.jpg',     3),
(9,  'Air Fryer 5L',        '1500W, 8 preset programs, digital display', 3999.00, 20, '/images/airfryer.jpg',  4),
(10, 'Coffee Maker',        'Drip coffee, 12 cup capacity, programmable', 2999.00, 35, '/images/coffee.jpg',   4);

-- Sample Users (password = "password123" BCrypt hashed - for display only)
INSERT INTO users (id, name, email, phone, address, created_at) VALUES
(1, 'Kiran Amancha', 'kiran@example.com', '9876543210', 'Warangal, Telangana', CURRENT_TIMESTAMP),
(2, 'Priya Sharma',  'priya@example.com', '9123456780', 'Hyderabad, Telangana', CURRENT_TIMESTAMP);

-- Sample Orders
INSERT INTO orders (id, user_id, total_amount, status, created_at) VALUES
(1, 1, 70998.00, 'DELIVERED', CURRENT_TIMESTAMP),
(2, 2, 4999.00,  'PROCESSING', CURRENT_TIMESTAMP);

-- Order Items
INSERT INTO order_items (id, order_id, product_id, quantity, unit_price) VALUES
(1, 1, 1, 1, 65999.00),
(2, 1, 2, 1, 4999.00),
(3, 2, 2, 1, 4999.00);

