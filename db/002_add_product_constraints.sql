ALTER TABLE products
    ALTER COLUMN sku SET NOT NULL;
ALTER TABLE products
    ALTER COLUMN name SET NOT NULL;
ALTER TABLE products
    ALTER COLUMN price SET NOT NULL;

ALTER TABLE products
    ADD CONSTRAINT products_sku_unique UNIQUE (sku);
ALTER TABLE products
    ADD CONSTRAINT price_not_negative CHECK (price >= 0);
ALTER TABLE products
    ADD CONSTRAINT name_not_blank CHECK (length(trim(name)) > 0);