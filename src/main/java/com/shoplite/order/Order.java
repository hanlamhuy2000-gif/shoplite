package com.shoplite.order;

public class Order {
    private OrderStatus status = OrderStatus.PENDING;

    public OrderStatus getStatus() {
        return status;
    }

    public void moveTo(OrderStatus next) {
        if (next == null) {
            throw new IllegalArgumentException("Next status must not be null");

        }

        if (!status.canMoveTo(next)) {
            throw new IllegalArgumentException("Cannot move order from " + status + " to " + next);
        }
        status = next;
    }
}
