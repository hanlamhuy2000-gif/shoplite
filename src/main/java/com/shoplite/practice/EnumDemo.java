package com.shoplite.practice;

import com.shoplite.customer.MemberTier;
import com.shoplite.order.Order;
import com.shoplite.order.OrderStatus;
import com.shoplite.payment.PaymentStatus;

public class EnumDemo {
    public static void main(String[] args) {
        MemberTier tier = MemberTier.GOLD;

        System.out.println(tier);

        for (MemberTier t : MemberTier.values()) {
            System.out.println("- " + t);
        }

        System.out.println(tier == MemberTier.GOLD);

        Order order = new Order();
        System.out.println(order.getStatus());

        order.moveTo(OrderStatus.PAID);
        System.out.println(order.getStatus());

        order.moveTo(OrderStatus.SHIPPED);
        System.out.println(order.getStatus());

        order.moveTo(OrderStatus.DELIVERED);
        System.out.println(order.getStatus());

        try {
            order.moveTo(OrderStatus.PENDING);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        Order order2 = new Order();
        order2.moveTo(OrderStatus.CANCELLED);
        System.out.println(order2.getStatus());

        try {
            order2.moveTo(OrderStatus.PAID);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(PaymentStatus.UNPAID.canMoveTo(PaymentStatus.PAID));      // TRUE
        System.out.println(PaymentStatus.PAID.canMoveTo(PaymentStatus.UNPAID));      // FALSE
        System.out.println(PaymentStatus.REFUNDED.canMoveTo(PaymentStatus.PAID));    // FALSE
    }
}
