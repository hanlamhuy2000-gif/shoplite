package com.shoplite.practice;

import java.util.*;

public class Practice07 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("An");
        names.add("Binh");
        names.add("Chi");
        System.out.println(names.size());
        System.out.println(names.get(1));
        names.remove(0);
        System.out.println(names);
        System.out.println(names.get(0));
        System.out.println(names.contains("An"));

        List<Integer> prices = new ArrayList<>();
        prices.add(50_000);
        prices.add(120_000);
        prices.add(30_000);
        prices.add(200_000);

        long total = 0;
        long max = 0;

        for (int price : prices) {
            total += price;
            if (price > max) {
                max = price;
            }
        }
        System.out.println("Total: " + total);
        System.out.println("Max: " + max);

        Map<String, String> phoneBook = new HashMap<>();
        phoneBook.put("An", "0901");
        phoneBook.put("Binh", "0902");
        phoneBook.put("An", "0999");
        phoneBook.put("Quan", "0999");
        System.out.println(phoneBook);
        System.out.println(phoneBook.size());
        System.out.println(phoneBook.get("An"));
        System.out.println(phoneBook.get("Dung"));
        System.out.println(phoneBook.getOrDefault("Dung", "unknown"));


        List<String> sold = List.of("áo", "mũ", "áo", "vớ", "áo", "mũ");
        Map<String, Integer> soldCount = new HashMap<>();
        for (String item : sold) {
            int current = soldCount.getOrDefault(item, 0);
            int updated = current + 1;
            soldCount.put(item, updated);

            System.out.println(item + " -> " + updated);
        }
        int countAo = soldCount.getOrDefault("áo", 0);
        int countMu = soldCount.getOrDefault("mũ", 0);
        int countVo = soldCount.getOrDefault("vớ", 0);

        for (Map.Entry<String, Integer> entry : soldCount.entrySet()) {
            System.out.println("Total " + entry.getKey() + ": " + entry.getValue());
        }

        Map<Book, Integer> library = new HashMap<>();
        library.put(new Book("Java"), 1);
        library.put(new Book("Java"), 2);
        System.out.println(library.size());

    }
}

class Book {
    private final String title;

    Book(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return title;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(title, book.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }
}

