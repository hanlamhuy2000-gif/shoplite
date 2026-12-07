package com.shoplite.customer;

public enum MemberTier {
    NONE(0), SILVER(5), GOLD(10), PLATINUM(15);

    private final long discountPercent;

    MemberTier(long discountPercent) {
        this.discountPercent = discountPercent;
    }

    public long getDiscountPercent() {
        return discountPercent;
    }

}
