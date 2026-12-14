CREATE TABLE customers (
                           id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                           full_name VARCHAR(100) NOT NULL CHECK (btrim(full_name) <> ''),
                           phone VARCHAR(15) NOT NULL UNIQUE,
                           email VARCHAR(255) UNIQUE,
                           address VARCHAR(300)
);