package com.shoplite.customer;

public class Customer {
    private final String name;
    private final String email;
    private final MemberTier tier;

    public Customer(String name, String email, MemberTier tier) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Customer name must not be blank, got: '" + name + "'");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email must contain '@', got: '" + email + "'");
        }
        if (tier == null) {
            throw new IllegalArgumentException("Member tier must not be null");
        }

        this.name = name;
        this.email = email;
        this.tier = tier;
    }

    @Override
    public String toString() {
        return name + " (" + tier + ")";
    }

    public String getName() {
        return this.name;
    }

    public String getEmail() {
        return this.email;
    }

    public MemberTier getTier() {
        return tier;
    }
}
