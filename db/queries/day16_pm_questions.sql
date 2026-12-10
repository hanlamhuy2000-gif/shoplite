-- 1. How many products do we sell in total?
SELECT count(*) FROM products;
-- 2. What are our 3 most expensive products? (name and price)
SELECT name , price FROM products ORDER BY price DESC LIMIT 3;
-- 3. Marketing wants a "Under 100k" corner: all products below 100,000 ₫, cheapest first.
SELECT name , price FROM products WHERE price < 100000 ORDER BY PRICE;
-- 4. Show every jacket: names containing "khoác".
SELECT name , price FROM products WHERE name ILIKE '%khoác%';
-- 5. All bags and hats (SKU starts with BAG or HAT), sorted by price.
SELECT name , price FROM products WHERE sku LIKE 'BAG%' OR sku LIKE 'HAT%' ORDER BY price;
-- 6. Products from 400,000 to 600,000 ₫ (both included), sorted by price, then name.
SELECT name , price FROM products WHERE price >= 400000 AND price <= 600000 ORDER BY price , name;
-- 7. Free shipping starts at 500,000 ₫. How many products qualify on their
SELECT count(*) FROM products WHERE price >= 500000;
-- 8.The website shows 10 products per page, sorted by name. What's on page 2?
SELECT name , price FROM products  ORDER BY  name LIMIT 10 OFFSET 10;

SELECT name, price FROM products WHERE (sku LIKE 'SHIRT%' OR sku LIKE 'HAT%') AND price < 300000 ORDER BY price, id;