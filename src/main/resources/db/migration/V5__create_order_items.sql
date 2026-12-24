CREATE TABLE order_items (
     id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
     order_id BIGINT NOT NULL REFERENCES orders (id),
     product_id BIGINT NOT NULL REFERENCES products (id),
     quantity INT NOT NULL CHECK (quantity >= 1),
     unit_price BIGINT NOT NULL CHECK (unit_price >= 0),
     CONSTRAINT no_same_product UNIQUE (order_id,product_id)
    );

