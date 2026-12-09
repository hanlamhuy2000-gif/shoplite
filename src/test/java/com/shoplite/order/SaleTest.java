package com.shoplite.order;

import com.shoplite.product.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;


public class SaleTest {
    @Test
    void zeroQuantity_isRejected() {

        Product product = new Product("Dep", 23_000);
        assertThrows(IllegalArgumentException.class,
                () -> new Sale(product, 0, OrderStatus.PENDING));
    }

    @Test
    void nullStatus_isRejected() {
        Product product = new Product("Dep", 23000);
        assertThrows(IllegalArgumentException.class,
                () -> new Sale(product, 1, null));
    }
}
