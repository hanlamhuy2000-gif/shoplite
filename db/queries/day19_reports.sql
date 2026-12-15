SELECT count(*)   AS product_count,
       sum(price) AS total_of_prices,
       avg(price) AS average_price,
       min(price) AS cheapest,
       max(price) AS most_expensive
FROM products;

SELECT name, price FROM products ORDER BY price DESC LIMIT 1;

SELECT category_id, count(*) AS product_count
FROM products
GROUP BY category_id
ORDER BY category_id;

SELECT cat.name,
       count(*)            AS product_count,
       round(avg(p.price)) AS average_price,
       min(p.price)        AS cheapest,
       max(p.price)        AS most_expensive
FROM categories cat
         JOIN products p ON cat.id = p.category_id
GROUP BY cat.name
ORDER BY product_count DESC, cat.name;*/

SELECT o.id AS order_id,
       o.status

FROM orders o
         JOIN order_items oi ON oi.order_id = o.id
GROUP BY o.id
ORDER BY o.id;

--Step 3
SELECT o.id                             AS order_id,
       o.status,
       sum(oi.quantity * oi.unit_price) AS order_total
FROM orders o
         JOIN order_items oi ON oi.order_id = o.id
GROUP BY o.id, o.status
ORDER BY o.id;


 -- HAVING
SELECT c.id                             AS customer_id,
       c.full_name                      AS customer_name,
       sum(oi.quantity * oi.unit_price) AS total_spend
FROM customers c
         JOIN orders o ON c.id = o.customer_id
         JOIN order_items oi ON o.id = oi.order_id
WHERE o.status IN ('PAID', 'SHIPPED', 'DELIVERED')
GROUP BY c.id, c.full_name
HAVING sum(oi.quantity * oi.unit_price) > 1500000
ORDER BY total_spend DESC;

--Month

SELECT to_char(date_trunc('month', o.created_at), 'YYYY-MM')          AS order_month,
       count(distinct o.id)                                           AS order_per_month,
       sum(oi.quantity * oi.unit_price)                               AS revenue,
       round(sum(oi.quantity * oi.unit_price) / count(distinct o.id)) AS avg_order_value
FROM orders o
         JOIN order_items oi ON o.id = oi.order_id
WHERE o.status IN ('PAID', 'SHIPPED', 'DELIVERED')
GROUP BY order_month
ORDER BY order_month;
