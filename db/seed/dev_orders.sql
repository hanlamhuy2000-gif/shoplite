-- Development seed data: customers, orders and order items (NOT a migration)
-- Run AFTER db/seed/dev_products.sql.
--   \i 'C:/dev/shoplite/db/seed/dev_orders.sql'
--
-- Ids are never hard-coded: customers are found by phone, products by SKU.

-- 1. Customers. ON CONFLICT (phone) DO NOTHING = skip a customer whose phone
--    already exists (Lan and Minh may already be in your database). 
INSERT INTO customers (full_name, phone, email, address) VALUES
                                                             ('Lan', '0901234567', NULL, '12 Lê Lợi, Q1'),
                                                             ('Minh', '0987654321', NULL, '5 Trần Phú, Q3'),
                                                             ('Nguyễn Văn An', '0912000001', 'an.nguyen@example.com', '20 Nguyễn Huệ, Q1'),
                                                             ('Trần Thị Bình', '0912000002', 'binh.tran@example.com', '8 Võ Văn Tần, Q3'),
                                                             ('Lê Hoàng Cường', '0912000003', NULL, '101 Cách Mạng Tháng 8, Q10'),
                                                             ('Phạm Thu Dung', '0912000004', 'dung.pham@example.com', '45 Phan Xích Long, Phú Nhuận'),
                                                             ('Võ Minh Đức', '0912000005', NULL, '3 Lý Tự Trọng, Q1'),
                                                             ('Đặng Ngọc Hoa', '0912000006', 'hoa.dang@example.com', '77 Hai Bà Trưng, Q3'),
                                                             ('Bùi Anh Tuấn', '0912000007', NULL, '15 Điện Biên Phủ, Bình Thạnh'),
                                                             ('Hồ Thảo Vy', '0912000008', 'vy.ho@example.com', NULL)
    ON CONFLICT (phone) DO NOTHING;

-- 2. Orders with their items.
-- Each block inserts ONE order, then uses the new order's id for its items.
-- (WITH ... RETURNING is a CTE: you'll learn it on Day 20. Just run it today.)

-- order 1: 0912000001, DELIVERED
WITH new_order AS (
INSERT INTO orders (customer_id, status, created_at)
VALUES ((SELECT id FROM customers WHERE phone = '0912000001'), 'DELIVERED', '2026-10-05 09:12+07')
    RETURNING id
    )
INSERT INTO order_items (order_id, product_id, quantity, unit_price)
SELECT new_order.id, p.id, v.qty, v.price
FROM new_order,
     (VALUES ('SHOE-005', 1, 450000), ('SOCK-040', 2, 99000)) AS v (sku, qty, price)
         JOIN products p ON p.sku = v.sku;

-- order 2: 0912000002, DELIVERED
WITH new_order AS (
INSERT INTO orders (customer_id, status, created_at)
VALUES ((SELECT id FROM customers WHERE phone = '0912000002'), 'DELIVERED', '2026-10-12 14:30+07')
    RETURNING id
    )
INSERT INTO order_items (order_id, product_id, quantity, unit_price)
SELECT new_order.id, p.id, v.qty, v.price
FROM new_order,
     (VALUES ('SHIRT-017', 1, 550000)) AS v (sku, qty, price)
         JOIN products p ON p.sku = v.sku;

-- order 3: 0912000001, DELIVERED
WITH new_order AS (
INSERT INTO orders (customer_id, status, created_at)
VALUES ((SELECT id FROM customers WHERE phone = '0912000001'), 'DELIVERED', '2026-10-28 20:05+07')
    RETURNING id
    )
INSERT INTO order_items (order_id, product_id, quantity, unit_price)
SELECT new_order.id, p.id, v.qty, v.price
FROM new_order,
     (VALUES ('BAG-033', 1, 650000), ('ACC-044', 1, 130000)) AS v (sku, qty, price)
         JOIN products p ON p.sku = v.sku;

-- order 4: 0987654321, CANCELLED
WITH new_order AS (
INSERT INTO orders (customer_id, status, created_at)
VALUES ((SELECT id FROM customers WHERE phone = '0987654321'), 'CANCELLED', '2026-11-02 11:00+07')
    RETURNING id
    )
INSERT INTO order_items (order_id, product_id, quantity, unit_price)
SELECT new_order.id, p.id, v.qty, v.price
FROM new_order,
     (VALUES ('ACC-043', 1, 1650000)) AS v (sku, qty, price)
         JOIN products p ON p.sku = v.sku;

-- order 5: 0912000003, DELIVERED
WITH new_order AS (
INSERT INTO orders (customer_id, status, created_at)
VALUES ((SELECT id FROM customers WHERE phone = '0912000003'), 'DELIVERED', '2026-11-03 08:45+07')
    RETURNING id
    )
INSERT INTO order_items (order_id, product_id, quantity, unit_price)
SELECT new_order.id, p.id, v.qty, v.price
FROM new_order,
     (VALUES ('PANTS-022', 2, 420000), ('SHIRT-012', 3, 150000)) AS v (sku, qty, price)
         JOIN products p ON p.sku = v.sku;

-- order 6: 0912000004, DELIVERED
WITH new_order AS (
INSERT INTO orders (customer_id, status, created_at)
VALUES ((SELECT id FROM customers WHERE phone = '0912000004'), 'DELIVERED', '2026-11-11 21:11+07')
    RETURNING id
    )
INSERT INTO order_items (order_id, product_id, quantity, unit_price)
SELECT new_order.id, p.id, v.qty, v.price
FROM new_order,
     (VALUES ('SHIRT-021', 1, 1400000), ('HAT-030', 1, 60000)) AS v (sku, qty, price)
         JOIN products p ON p.sku = v.sku;

-- order 7: 0912000002, SHIPPED
WITH new_order AS (
INSERT INTO orders (customer_id, status, created_at)
VALUES ((SELECT id FROM customers WHERE phone = '0912000002'), 'SHIPPED', '2026-11-20 16:20+07')
    RETURNING id
    )
INSERT INTO order_items (order_id, product_id, quantity, unit_price)
SELECT new_order.id, p.id, v.qty, v.price
FROM new_order,
     (VALUES ('SHOE-009', 1, 1250000)) AS v (sku, qty, price)
         JOIN products p ON p.sku = v.sku;

-- order 8: 0901234567, DELIVERED
WITH new_order AS (
INSERT INTO orders (customer_id, status, created_at)
VALUES ((SELECT id FROM customers WHERE phone = '0901234567'), 'DELIVERED', '2026-11-25 10:00+07')
    RETURNING id
    )
INSERT INTO order_items (order_id, product_id, quantity, unit_price)
SELECT new_order.id, p.id, v.qty, v.price
FROM new_order,
     (VALUES ('SCARF-037', 1, 210000), ('ACC-048', 4, 20000)) AS v (sku, qty, price)
         JOIN products p ON p.sku = v.sku;

-- order 9: 0912000005, PAID
WITH new_order AS (
INSERT INTO orders (customer_id, status, created_at)
VALUES ((SELECT id FROM customers WHERE phone = '0912000005'), 'PAID', '2026-12-01 09:30+07')
    RETURNING id
    )
INSERT INTO order_items (order_id, product_id, quantity, unit_price)
SELECT new_order.id, p.id, v.qty, v.price
FROM new_order,
     (VALUES ('SHIRT-020', 1, 1800000)) AS v (sku, qty, price)
         JOIN products p ON p.sku = v.sku;

-- order 10: 0912000003, PAID
WITH new_order AS (
INSERT INTO orders (customer_id, status, created_at)
VALUES ((SELECT id FROM customers WHERE phone = '0912000003'), 'PAID', '2026-12-03 19:40+07')
    RETURNING id
    )
INSERT INTO order_items (order_id, product_id, quantity, unit_price)
SELECT new_order.id, p.id, v.qty, v.price
FROM new_order,
     (VALUES ('SHOE-001', 1, 350000), ('SOCK-039', 1, 49000)) AS v (sku, qty, price)
         JOIN products p ON p.sku = v.sku;

-- order 11: 0912000004, PENDING
WITH new_order AS (
INSERT INTO orders (customer_id, status, created_at)
VALUES ((SELECT id FROM customers WHERE phone = '0912000004'), 'PENDING', '2026-12-08 22:15+07')
    RETURNING id
    )
INSERT INTO order_items (order_id, product_id, quantity, unit_price)
SELECT new_order.id, p.id, v.qty, v.price
FROM new_order,
     (VALUES ('BAG-036', 1, 2200000)) AS v (sku, qty, price)
         JOIN products p ON p.sku = v.sku;

-- order 12: 0912000001, PENDING
WITH new_order AS (
INSERT INTO orders (customer_id, status, created_at)
VALUES ((SELECT id FROM customers WHERE phone = '0912000001'), 'PENDING', '2026-12-10 07:55+07')
    RETURNING id
    )
INSERT INTO order_items (order_id, product_id, quantity, unit_price)
SELECT new_order.id, p.id, v.qty, v.price
FROM new_order,
     (VALUES ('ACC-042', 1, 499000), ('HAT-028', 2, 90000), ('ACC-046', 3, 15000)) AS v (sku, qty, price)
         JOIN products p ON p.sku = v.sku;