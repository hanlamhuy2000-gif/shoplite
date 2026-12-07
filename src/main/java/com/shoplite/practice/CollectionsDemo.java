package com.shoplite.practice;

import com.shoplite.cart.Cart;
import com.shoplite.pricing.PriceCalculator;
import com.shoplite.product.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CollectionsDemo {
    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        products.add(new Product("Áo thun", 250_000));
        products.add(new Product("Mũ", 120_000));
        System.out.println("Size: " + products.size());

        products.add(new Product("Vớ", 45_000));
        System.out.println("Size: " + products.size());
        System.out.println("First: " + products.get(0));

        for (Product p : products) {
            System.out.println(" - " + p);
        }

        products.remove(0);
        System.out.println("After remove: " + products);

        System.out.println("--- map ---");
        Map<String, Integer> stock = new HashMap<>();
        stock.put("Áo thun", 10);
        stock.put("Mũ", 5);

        System.out.println(stock.get("Áo thun"));
        stock.put("Áo thun", 7);
        System.out.println(stock.get("Áo thun"));
        System.out.println(stock.size());
        System.out.println(stock.get("Vớ"));
        System.out.println(stock.getOrDefault("Vớ", 0));

        System.out.println("--- cart ---");

        Product newShirt = new Product("áo mưa", 300_000);
        Product newShirtSecond = new Product("áo mưa", 300_000);

        Cart newCart = new Cart();
        newCart.add(newShirt, 2);
        newCart.add(newShirtSecond, 1);


        PriceCalculator.check("Test 1:same product twice -> 1 line", 1, newCart.lineCount());
        PriceCalculator.check("Test 1: subtotal", 900_000, newCart.subtotal());


        Product hat = new Product("Mũ", 120_000);

// Test 2: a different product → a new line
        newCart.add(hat, 1);
        PriceCalculator.check("Test 2: different product -> 2 lines", 2, newCart.lineCount());
        PriceCalculator.check("Test 2: subtotal", 1_020_000, newCart.subtotal());

// Test 3: remove a product completely
        newCart.remove(newShirt);
        PriceCalculator.check("Test 3: after remove -> lines", 1, newCart.lineCount());
        PriceCalculator.check("Test 3: subtotal", 120_000, newCart.subtotal());

// Test 4: invalid quantity (last, because it stops the program)
        newCart.add(hat, 0);


    }
}
