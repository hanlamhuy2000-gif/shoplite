-- WARNING: run this file ONCE on a fresh database.
-- Customers are skipped if they exist, but orders are NOT: running it twice duplicates every order.
SELECT o.id                        AS order_id,
       c.full_name,
       p.name                      AS product,
       oi.quantity,
       oi.unit_price,
       oi.quantity * oi.unit_price AS line_total,
       o.created_at,
       o.status
FROM orders o
         JOIN customers c ON c.id = o.customer_id
         JOIN order_items oi ON o.id = oi.order_id
         JOIN products p ON p.id = oi.product_id
WHERE c.phone = '0912000001'
ORDER BY o.created_at, p.name;


SELECT c.full_name, o.id AS order_id
FROM customers c
         LEFT JOIN orders o ON c.id = o.customer_id
WHERE o.id is NULL
ORDER BY c.full_name;


SELECT c.full_name, o.id AS order_id
FROM customers c
         LEFT JOIN orders o ON c.id = o.customer_id AND o.status <> 'CANCELLED'
WHERE o.id is NULL
ORDER BY c.full_name;

-- 1. Products never ordered: name and price, most expensive first. (Same pattern, different tables. Which table is "left"?)
SELECT p.name, p.price
FROM products p
         LEFT JOIN order_items oi ON p.id = oi.product_id
WHERE oi.id is NULL
ORDER BY p.price DESC, p.name ASC;

-- 2. Shipping team: for every order with status PAID, show the order id, customer name, phone and address.
SELECT o.id AS order_id, c.full_name, c.phone, c.address
FROM orders o
         JOIN customers c ON c.id = o.customer_id
WHERE o.status = 'PAID'
ORDER BY c.full_name, o.id;

-- 3. Everything sold in the "Áo" category: product name, quantity, unit price, and the customer's name. (You'll need 5 tables. Draw the path first, on paper or in a comment: categories → products → … → customers.)
SELECT p.name, oi.quantity, oi.unit_price, c.full_name
FROM customers c
         JOIN orders o ON c.id = o.customer_id
         JOIN order_items oi ON o.id = oi.order_id
         JOIN products p ON p.id = oi.product_id
         JOIN categories cat ON cat.id = p.category_id
WHERE (o.status = 'PAID'
    OR o.status = 'DELIVERED')
  AND cat.name = 'Áo'
ORDER BY p.name, c.full_name;
