ALTER TABLE products ADD COLUMN stock INTEGER NOT NULL DEFAULT 0;
ALTER TABLE products ADD CONSTRAINT stock_not_negative CHECK (stock >= 0);