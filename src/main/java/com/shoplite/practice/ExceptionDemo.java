package com.shoplite.practice;

import com.shoplite.cart.Cart;
import com.shoplite.inventory.Inventory;
import com.shoplite.inventory.OutOfStockException;
import com.shoplite.product.Product;

import java.util.Map;

public class ExceptionDemo {
    public static void main(String[] args) {
        System.out.println("Start");

        try {
            System.out.println("Creating a product...");
            Product broken = new Product("Áo thun", 250_000);
            System.out.println("Created: " + broken);
        } catch (IllegalArgumentException e) {
            System.out.println("Could not create product: " + e.getMessage());
        }

        System.out.println("End");

        Inventory inventory = new Inventory();
        Product shirt = new Product("Áo thun", 250_000);
        inventory.addStock(shirt, 5);
        inventory.reserve(shirt, 3);
        System.out.println("Available after first order: " + inventory.available(shirt));

        try {
            inventory.reserve(shirt, 5);
        } catch (OutOfStockException e) {
            System.out.println("Sorry: " + e.getMessage());
        }
        System.out.println("Available after failed order: " + inventory.available(shirt));

        System.out.println("--- checkout ---");
        Inventory shop = new Inventory();
        Product tshirt = new Product("Áo thun", 250_000);
        Product cap = new Product("Mũ", 120_000);
        shop.addStock(tshirt, 5);
        shop.addStock(cap, 2);

        String[] customers = {"An", "Binh", "Chi"};
        Product[] products = {tshirt, cap, tshirt};
        int[] quantities = {2, 3, 3};

        for (int i = 0; i < customers.length; i++) {
            try {
                shop.reserve(products[i], quantities[i]);
                System.out.println(customers[i] + ": order confirmed");
            } catch (OutOfStockException e) {
                System.out.println(customers[i] + ": sorry, only " + e.getAvailable()
                        + " " + e.getProduct().getName() + " left");
            } finally {
                System.out.println("(processed " + customers[i] + ")");
            }
        }
        Inventory store = new Inventory();
        Product raincoat = new Product("Áo mưa", 300_000);
        Product hat = new Product("Mũ", 120_000);
        store.addStock(raincoat, 5);
        store.addStock(hat, 1);

        Cart cart = new Cart();
        cart.add(raincoat, 2);
        cart.add(hat, 3);          // only 1 hat in stock!

        try {
            checkout(cart, store);
            System.out.println("Checkout OK");
        } catch (OutOfStockException e) {
            System.out.println("Checkout failed: " + e.getMessage());
        }
        System.out.println("Raincoats left: " + store.available(raincoat));
        System.out.println("Hats left: " + store.available(hat));


    }

    static void checkout(Cart cart, Inventory inventory) {   // ← its own method, AFTER main
        for (Map.Entry<Product, Integer> entry : cart.getItems().entrySet()) {
            Product product = entry.getKey();
            int quantity = entry.getValue();
            inventory.reserve(product, quantity);
        }
    }
}