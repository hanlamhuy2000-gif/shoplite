package com.shoplite.cart;

import com.shoplite.product.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CartTest {

    @Test
    void addAProductTwice() {
        Cart cart = new Cart();
        cart.add(new Product("Giày", 300_000), 1);
        cart.add(new Product("Giày", 300_000), 3);


        assertEquals(1, cart.lineCount());
        assertEquals(1_200_000, cart.subtotal());
    }

    @Test
    void anotherProduct() {
        Cart cart = new Cart();
        cart.add(new Product("Giày", 300_000), 1);
        cart.add(new Product("Khăn", 55_000), 5);

        assertEquals(2, cart.lineCount());
        assertEquals(575_000, cart.subtotal());
    }

    @Test
    void removeProduct() {
        Cart cart = new Cart();
        cart.add(new Product("Khăn", 55_000), 13);
        cart.remove(new Product("Khăn", 55_000));

        assertEquals(0, cart.lineCount());
        assertEquals(0, cart.subtotal());
    }

    @Test
    void add_0_product() {
        Cart cart = new Cart();
        assertThrows(IllegalArgumentException.class,
                () -> cart.add(new Product("Khăn", 55_000), 0));
    }

}
