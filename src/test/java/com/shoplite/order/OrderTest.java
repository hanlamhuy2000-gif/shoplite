package com.shoplite.order;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class OrderTest {
    //Green
    @Test
    void newOrder_isPending() {
        Order order = new Order();
        assertEquals(OrderStatus.PENDING, order.getStatus());
    }

    //Green
    @Test
    void pending_canMoveToPaid() {
        Order order = new Order();
        order.moveTo(OrderStatus.PAID);
        assertEquals(OrderStatus.PAID, order.getStatus());
    }

    //Green
    @Test
    void delivered_cannotBeCancelled() {
        Order order = new Order();
        order.moveTo(OrderStatus.PAID);
        order.moveTo(OrderStatus.SHIPPED);
        order.moveTo(OrderStatus.DELIVERED);

        assertThrows(IllegalArgumentException.class,
                () -> order.moveTo(OrderStatus.CANCELLED));
    }

    //Green
    @Test
    void moveTo_null_isRejected() {
        Order order = new Order();
        assertThrows(IllegalArgumentException.class,
                () -> order.moveTo(null));

    }

}
