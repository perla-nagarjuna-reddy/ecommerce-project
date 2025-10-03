-- Insert into Orders
INSERT INTO Orders (order_status, total_price) VALUES
('PENDING', 499.99),
('DELIVERED', 250.50),
('CANCELLED', 20.00),
('DELIVERED', 100.00),
('PENDING', 899.99);

-- Insert into orders
INSERT INTO orders (order_status, total_price) VALUES
('PENDING', 499.99),
('DELIVERED', 250.50),
('CANCELLED', 20.00),
('DELIVERED', 100.00),
('PENDING', 899.99);

-- Insert into order_item and associate with orders via foreign key
INSERT INTO order_item (product_id, quantity, order_id) VALUES
(101, 2, 1),
(102, 1, 1),
(103, 5, 2),
(104, 3, 2),
(105, 10, 3),
(106, 4, 3),
(107, 2, 4),
(108, 7, 4),
(109, 1, 5),
(110, 6, 5);

