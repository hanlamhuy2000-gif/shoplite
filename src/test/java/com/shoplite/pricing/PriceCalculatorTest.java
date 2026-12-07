package com.shoplite.pricing;

import com.shoplite.customer.MemberTier;
import com.shoplite.product.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PriceCalculatorTest {

    @Test
    void noneTier_750k_getsFreeShipping() {
        long total = PriceCalculator.calculateTotal(new Product("Áo thun", 250_000), 3, MemberTier.NONE);
        assertEquals(825_000, total);
    }

    @Test
    void goldTier_500k_discountDropsBelowFreeShipping() {
        long total = PriceCalculator.calculateTotal(new Product("Áo thun", 250_000), 2, MemberTier.GOLD);
        assertEquals(525_000, total);
    }

    @Test
    void noneTier_exactly500k_getsFreeShipping() {
        long total = PriceCalculator.calculateTotal(new Product("Áo thun", 100_000), 5, MemberTier.NONE);
        assertEquals(550_000, total);
    }

    @Test
    void platinumTier_rounding() {
        long total = PriceCalculator.calculateTotal(new Product("Áo thun", 12_345), 1, MemberTier.PLATINUM);
        assertEquals(41_542, total);
    }

    @Test
    void silverTier_freeShippingAfterDiscount() {
        long total = PriceCalculator.calculateTotal(new Product("Áo thun", 200_000), 3, MemberTier.SILVER);
        assertEquals(627_000, total);
    }

    @Test
    void zeroQuantity_isRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> PriceCalculator.calculateTotal(new Product("Áo thun", 250_000), 0, MemberTier.NONE));
    }

    @Test
    void nullTier_isRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> PriceCalculator.calculateTotal(new Product("Áo thun", 250_000), 3, null));
    }

    @Test
    void nullProduct_isRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> PriceCalculator.calculateTotal(null, 1, MemberTier.NONE));
    }
}
