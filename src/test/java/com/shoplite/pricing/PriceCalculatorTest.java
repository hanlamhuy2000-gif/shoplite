package com.shoplite.pricing;

import com.shoplite.customer.MemberTier;
import com.shoplite.product.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PriceCalculatorTest {

    @Test
    void noneTier_750k_getsFreeShipping() {
        long total = PriceCalculator.calculateTotal(new Product("Áo thun", 250_000), 3, MemberTier.NONE);
        assertEquals(825_000, total);
    }
}
