package com.shoplite.pricing;

import com.shoplite.customer.MemberTier;
import com.shoplite.product.Product;

public class PriceCalculator {


    static final long FREE_SHIPPING_THRESHOLD = 500_000;
    static final long VAT_PERCENT = 10;
    static final long SHIPPING_FEE = 30_000;

    private PriceCalculator() {
    }

    public static long percentOfRounded(long amount, long percent) {
        return (amount * percent + 50) / 100;
    }

    public static long perMilleOfRounded(long amount, long perMille) {   // per mille = per thousand (‰)
        return (amount * perMille + 500) / 1000;
    }

    public static long calculateTotal(Product product, int quantity, MemberTier tier) {
        if (product == null) {
            throw new IllegalArgumentException("Product must not be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive, got: " + quantity);
        }
        if (tier == null) {
            throw new IllegalArgumentException("Member tier must not be null");
        }
        long subtotal = product.getPrice() * quantity;
        long discountPercent = tier.getDiscountPercent();
        long discount = percentOfRounded(subtotal, discountPercent);
        long discountedSubtotal = subtotal - discount;

        // Business rule (PM confirmed): threshold applies to the DISCOUNTED subtotal
        long shipping;
        if (discountedSubtotal >= FREE_SHIPPING_THRESHOLD) {
            shipping = 0;
        } else {
            shipping = SHIPPING_FEE;
        }
        long vat = percentOfRounded(discountedSubtotal, VAT_PERCENT);

        return discountedSubtotal + vat + shipping;
    }

}
