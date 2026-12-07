package com.shoplite.order;

public class Order {
    private OrderStatus status = OrderStatus.PENDING;

    public OrderStatus getStatus() {
        return status;
    }

    public void moveTo(OrderStatus next) {
        if (!status.canMoveTo(next)) {
            throw new IllegalStateException("Cannot move order from " + status + " to " + next);
        }
        status = next;
    }
}
