package com.shoplite.practice;

import com.shoplite.order.OrderStatus;
import com.shoplite.order.Sale;
import com.shoplite.product.Product;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamDemo {
    public static void main(String[] args) {
        List<Product> products = List.of(
                new Product("Áo thun", 250_000),
                new Product("Mũ", 120_000),
                new Product("Vớ", 45_000),
                new Product("Áo mưa", 300_000)
        );

        System.out.println("--- loop version ---");
        for (Product p : products) {
            if (p.getPrice() >= 100_000) {
                System.out.println(p);
            }
        }

        System.out.println("--- Stream version ---");
        products.stream()
                .filter(p -> p.getPrice() >= 100_000)
                .filter(p -> p.getName().startsWith("Áo"))
                .forEach(p -> System.out.println(p));


        System.out.println("--- total ---");
        long total = products.stream()
                .mapToLong(p -> p.getPrice())
                .sum();
        System.out.println(total);

        System.out.println("--- total2 ---");
        long expensiveTotal = products.stream()
                .filter(p -> p.getPrice() >= 100_000)
                .mapToLong(Product::getPrice)
                .sum();
        System.out.println(expensiveTotal);

        long cheapCount = products.stream()
                .filter(p -> p.getPrice() < 100_000)
                .count();
        System.out.println(cheapCount);

        Product shirt = new Product("Áo thun", 250_000);
        Product hat = new Product("Mũ", 120_000);
        Product socks = new Product("Vớ", 45_000);
        Product raincoat = new Product("Áo mưa", 300_000);

        List<Sale> sales = List.of(
                new Sale(shirt, 2, OrderStatus.DELIVERED),
                new Sale(hat, 1, OrderStatus.PAID),
                new Sale(raincoat, 1, OrderStatus.CANCELLED),
                new Sale(socks, 4, OrderStatus.PENDING),
                new Sale(shirt, 1, OrderStatus.SHIPPED),
                new Sale(raincoat, 2, OrderStatus.DELIVERED)
        );

        System.out.println("--- Sale ---");
        long revenue = sales.stream()
                .filter(s -> s.getStatus() != OrderStatus.CANCELLED)
                .mapToLong(s -> s.lineTotal())
                .sum();
        System.out.println(revenue);

        Map<OrderStatus, Long> countByStatus = new HashMap<>();
// for (Sale s : sales) mean for each "Sale"  called "s" in "sales"
        for (Sale s : sales) {
            OrderStatus status = s.getStatus();
            long current = countByStatus.getOrDefault(status, 0L);
            long updated = current + 1L;
            countByStatus.put(status, updated);
        }
        System.out.println(countByStatus);

        Map<OrderStatus, Long> countByStatus2 = sales.stream()
                .collect(Collectors.groupingBy(Sale::getStatus, Collectors.counting()));
        System.out.println(countByStatus2);

        Map<Product, Long> revenueByProduct = new HashMap<>();
        for (Sale s : sales) {
            // skip cancelled sales
            if (s.getStatus() == OrderStatus.CANCELLED) {
                continue;
            }
            // 1. take the KEY out of the sale     (which getter?)
            Product product = s.getProduct();
            long current = revenueByProduct.getOrDefault(product, 0L);
            long updated = current + s.lineTotal();
            revenueByProduct.put(product, updated);


        }
        System.out.println(revenueByProduct);

        System.out.println("--- top 3 products ---");
        revenueByProduct.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .forEach(e -> System.out.println(e.getKey().getName() + ": " + e.getValue() + " VND"));
    }
}
