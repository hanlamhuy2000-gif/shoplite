package com.shoplite.product;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductCatalogTest {

    @Test
    void findBySku_knownSku_ReturnProduct() {
        ProductCatalog catalog = new ProductCatalog();
        String sku = "SHOE-001";
        catalog.add(sku, new Product("Giay", 300_000));
        Product found = catalog.findBySku("SHOE-001").orElseThrow();

        assertEquals(new Product("Giay", 300_000), found);
    }

    @Test
    void findBySku_unknownSku_isEmpty() {
        ProductCatalog catalog = new ProductCatalog();
        assertTrue(catalog.findBySku("NOPE-999").isEmpty());
    }

    @Test
    void add_nullSku_isRejected() {
        ProductCatalog catalog = new ProductCatalog();
        Product shoe = new Product("Giay", 300_000);

        assertThrows(IllegalArgumentException.class,
                () -> catalog.add(null, shoe));
    }

    @Test
    void add_nullProduct_isRejected() {
        ProductCatalog catalog = new ProductCatalog();
        String sku = "999-SIL";
        assertThrows(IllegalArgumentException.class,
                () -> catalog.add(sku, null));
    }

}
