package com.shoplite.payment;

public enum PaymentStatus {
    // khai báo các Enum
    UNPAID, PAID, REFUNDED;

    //tạo method canMoveTo  tôi đã queen cách
    public boolean canMoveTo(PaymentStatus next) {
        //Switch
        return switch (this) {
            case UNPAID -> next == PAID;
            case PAID -> next == REFUNDED;
            case REFUNDED -> false;
        };
    }
}
