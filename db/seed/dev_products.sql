-- Development seed data for ShopLite (NOT a migration: only for local/dev databases)
-- Adds 46 products. Run inside psql:  \i 'C:/dev/shoplite/db/seed/dev_products.sql'
-- Development seed data for ShopLite (NOT a migration: only for local/dev databases)
-- Run AFTER all numbered files in db/ (needs the categories from 006).
-- Adds 46 products. Run inside psql:  \i 'C:/dev/shoplite/db/seed/dev_products.sql'
--
-- category_id is looked up BY NAME, never hard-coded:
-- ids can differ from one database to another.

INSERT INTO products (sku, name, price, category_id)
VALUES ('SHOE-005', 'Giày thể thao nam', 450000, (SELECT id FROM categories WHERE name = 'Giày dép')),
       ('SHOE-006', 'Giày thể thao nữ', 420000, (SELECT id FROM categories WHERE name = 'Giày dép')),
       ('SHOE-007', 'Giày da công sở', 890000, (SELECT id FROM categories WHERE name = 'Giày dép')),
       ('SHOE-008', 'Giày lười', 350000, (SELECT id FROM categories WHERE name = 'Giày dép')),
       ('SHOE-009', 'Giày chạy bộ Pro', 1250000, (SELECT id FROM categories WHERE name = 'Giày dép')),
       ('SHOE-010', 'Dép tông', 45000, (SELECT id FROM categories WHERE name = 'Giày dép')),
       ('SHOE-011', 'Dép quai hậu', 120000, (SELECT id FROM categories WHERE name = 'Giày dép')),
       ('SHIRT-012', 'Áo thun trắng', 150000, (SELECT id FROM categories WHERE name = 'Áo')),
       ('SHIRT-013', 'Áo thun đen', 150000, (SELECT id FROM categories WHERE name = 'Áo')),
       ('SHIRT-014', 'Áo sơ mi trắng', 320000, (SELECT id FROM categories WHERE name = 'Áo')),
       ('SHIRT-015', 'Áo sơ mi kẻ sọc', 340000, (SELECT id FROM categories WHERE name = 'Áo')),
       ('SHIRT-016', 'Áo polo', 280000, (SELECT id FROM categories WHERE name = 'Áo')),
       ('SHIRT-017', 'Áo hoodie', 550000, (SELECT id FROM categories WHERE name = 'Áo')),
       ('SHIRT-018', 'Áo len cổ lọ', 480000, (SELECT id FROM categories WHERE name = 'Áo')),
       ('SHIRT-019', 'Áo khoác gió', 600000, (SELECT id FROM categories WHERE name = 'Áo')),
       ('SHIRT-020', 'Áo khoác da', 1800000, (SELECT id FROM categories WHERE name = 'Áo')),
       ('SHIRT-021', 'Áo dài truyền thống', 1500000, (SELECT id FROM categories WHERE name = 'Áo')),
       ('PANTS-022', 'Quần jean xanh', 420000, (SELECT id FROM categories WHERE name = 'Quần')),
       ('PANTS-023', 'Quần jean đen', 420000, (SELECT id FROM categories WHERE name = 'Quần')),
       ('PANTS-024', 'Quần kaki', 380000, (SELECT id FROM categories WHERE name = 'Quần')),
       ('PANTS-025', 'Quần short', 180000, (SELECT id FROM categories WHERE name = 'Quần')),
       ('PANTS-026', 'Quần tây công sở', 500000, (SELECT id FROM categories WHERE name = 'Quần')),
       ('PANTS-027', 'Quần jogger', 260000, (SELECT id FROM categories WHERE name = 'Quần')),
       ('HAT-028', 'Mũ lưỡi trai', 90000, (SELECT id FROM categories WHERE name = 'Mũ nón')),
       ('HAT-029', 'Mũ bucket', 110000, (SELECT id FROM categories WHERE name = 'Mũ nón')),
       ('HAT-030', 'Nón lá', 60000, (SELECT id FROM categories WHERE name = 'Mũ nón')),
       ('HAT-031', 'Mũ len', 85000, (SELECT id FROM categories WHERE name = 'Mũ nón')),
       ('BAG-032', 'Túi tote vải', 150000, (SELECT id FROM categories WHERE name = 'Túi ví')),
       ('BAG-033', 'Balo laptop', 650000, (SELECT id FROM categories WHERE name = 'Túi ví')),
       ('BAG-034', 'Túi đeo chéo', 390000, (SELECT id FROM categories WHERE name = 'Túi ví')),
       ('BAG-035', 'Ví da nam', 250000, (SELECT id FROM categories WHERE name = 'Túi ví')),
       ('BAG-036', 'Vali kéo 24 inch', 2200000, (SELECT id FROM categories WHERE name = 'Túi ví')),
       ('SCARF-037', 'Khăn lụa', 210000, (SELECT id FROM categories WHERE name = 'Phụ kiện')),
       ('SCARF-038', 'Khăn len', 95000, (SELECT id FROM categories WHERE name = 'Phụ kiện')),
       ('SOCK-039', 'Tất cổ ngắn (3 đôi)', 49000, (SELECT id FROM categories WHERE name = 'Phụ kiện')),
       ('SOCK-040', 'Tất thể thao (5 đôi)', 99000, (SELECT id FROM categories WHERE name = 'Phụ kiện')),
       ('ACC-041', 'Thắt lưng da', 270000, (SELECT id FROM categories WHERE name = 'Phụ kiện')),
       ('ACC-042', 'Kính mát', 499000, (SELECT id FROM categories WHERE name = 'Phụ kiện')),
       ('ACC-043', 'Đồng hồ dây da', 1650000, (SELECT id FROM categories WHERE name = 'Phụ kiện')),
       ('ACC-044', 'Ô gấp', 130000, (SELECT id FROM categories WHERE name = 'Phụ kiện')),
       ('ACC-045', 'Khẩu trang vải (10 cái)', 35000, (SELECT id FROM categories WHERE name = 'Phụ kiện')),
       ('ACC-046', 'Móc khóa', 15000, (SELECT id FROM categories WHERE name = 'Phụ kiện')),
       ('ACC-047', 'Găng tay', 75000, (SELECT id FROM categories WHERE name = 'Phụ kiện')),
       ('ACC-048', 'Kẹp tóc', 20000, (SELECT id FROM categories WHERE name = 'Phụ kiện')),
       ('ACC-049', 'Vòng tay bạc', 750000, (SELECT id FROM categories WHERE name = 'Phụ kiện')),
       ('ACC-050', 'Thẻ quà tặng', 500000, (SELECT id FROM categories WHERE name = 'Phụ kiện'));