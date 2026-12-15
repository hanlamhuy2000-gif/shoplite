-- compare
/*SELECT name, price
FROM products
WHERE price > (SELECT avg(price) FROM products)
ORDER BY price DESC;


SELECT count(*)
FROM products
WHERE price > 416240;

-- WITH
WITH product_sales AS (SELECT p.id             AS product_id,
                              p.name           AS name,
                              cat.id           AS category_id,
                              sum(oi.quantity) AS units_sold
                       FROM orders o
                                JOIN order_items oi ON o.id = oi.order_id
                                JOIN products p ON p.id = oi.product_id
                                JOIN categories cat ON cat.id = p.category_id
                       WHERE o.status IN ('PAID', 'SHIPPED', 'DELIVERED')
                       GROUP BY p.id, p.name, cat.id)
SELECT *
FROM product_sales
ORDER BY units_sold DESC, name;*/

-- Step 3: Window functions: ranking inside groups
/*WITH product_sales AS ( SELECT p.id             AS product_id,
                               p.name           AS name,
                               cat.id           AS category_id,
                               sum(oi.quantity) AS units_sold,
                               sum(oi.quantity * oi.unit_price) AS revenue
                        FROM orders o
                                 JOIN order_items oi ON o.id = oi.order_id
                                 JOIN products p ON p.id = oi.product_id
                                 JOIN categories cat ON cat.id = p.category_id
                        WHERE o.status IN ('PAID', 'SHIPPED', 'DELIVERED')
                        GROUP BY p.id, p.name, cat.id
                        )

SELECT category_id,
       name,
       units_sold,
       rank() OVER (PARTITION BY category_id ORDER BY units_sold, revenue DESC) AS rank_in_category
FROM product_sales
ORDER BY category_id, rank_in_category, name;*/

/*
-- only rank #1
WITH product_sales AS ( SELECT p.id             AS product_id,
                               p.name           AS name,
                               cat.id           AS category_id,
                               sum(oi.quantity) AS units_sold,
                               sum(oi.quantity * oi.unit_price) AS revenue
                        FROM orders o
                                 JOIN order_items oi ON o.id = oi.order_id
                                 JOIN products p ON p.id = oi.product_id
                                 JOIN categories cat ON cat.id = p.category_id
                        WHERE o.status IN ('PAID', 'SHIPPED', 'DELIVERED')
                        GROUP BY p.id, p.name, cat.id
),
     ranked AS (
         -- step 2: number each product inside its category
         SELECT category_id,
                name,
                units_sold,
                revenue,
                row_number() OVER (
               PARTITION BY category_id
               ORDER BY units_sold DESC, revenue DESC, name
           ) AS rank_in_category
         FROM product_sales
     )

SELECT * FROM ranked ORDER BY category_id, rank_in_category;*/

/*SELECT
       o.id AS order_id,

       o.created_at,
       row_number() OVER (
               PARTITION BY c.id
               ORDER BY o.created_at DESC, o.id DESC
            ) AS n
       FROM customers c
       JOIN orders o ON o.customer_id = c.id;

SELECT c.id AS customer_id,
       c.full_name,
       o.id AS order_id,
       o.status,
       o.created_at,
FROM customers c
         JOIN orders o ON o.customer_id = c.id;*/

/*WITH numbered AS (
    SELECT c.full_name,
           o.id AS order_id,
           o.status,
           o.created_at,
           row_number() OVER (
               PARTITION BY c.id
               ORDER BY o.created_at DESC, o.id DESC
           ) AS n
    FROM customers c
             JOIN orders o ON o.customer_id = c.id
)*/
SELECT full_name, order_id, status, created_at
FROM numbered
WHERE n = 1
ORDER BY full_name;

-- new example row
WITH numbered AS (
    SELECT c.full_name,
           o.id AS order_id,
           o.status,
           o.created_at,
           row_number() OVER (
               PARTITION BY c.id
               ORDER BY o.created_at DESC, o.id DESC
           ) AS n
    FROM customers c
    JOIN orders o ON o.customer_id = c.id
)
SELECT full_name, order_id, status, created_at
FROM numbered
WHERE n = 1
ORDER BY full_name;

---example 2

WITH product_sales AS ( SELECT p.id             AS product_id,
                               p.name           AS name,
                               cat.id           AS category_id,
                               sum(oi.quantity) AS units_sold,
                               sum(oi.quantity * oi.unit_price) AS revenue
                        FROM orders o
                                 JOIN order_items oi ON o.id = oi.order_id
                                 JOIN products p ON p.id = oi.product_id
                                 JOIN categories cat ON cat.id = p.category_id
                        WHERE o.status IN ('PAID', 'SHIPPED', 'DELIVERED')
                        GROUP BY p.id, p.name, cat.id )
SELECT category_id,
       name,
       revenue,
       sum(revenue) OVER (PARTITION BY category_id) AS category_revenue,
    round(100.0 * revenue / sum(revenue) OVER (PARTITION BY category_id)) AS pct_of_category
FROM product_sales
ORDER BY category_id, revenue DESC;