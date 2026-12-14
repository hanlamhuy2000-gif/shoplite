CREATE TABLE categories
(
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    products_id BIGINT REFERENCES products (id),
    name        VARCHAR(100) NOT NULL UNIQUE CHECK (trim(name) <> ''),
);
ALTER TABLE products ADD COLUMN category_id BIGINT NOT NULL REFERENCES categories (id);