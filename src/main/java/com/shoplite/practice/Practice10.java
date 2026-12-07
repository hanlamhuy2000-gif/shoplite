package com.shoplite.practice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Practice10 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(12, 75, 40, 98, 61, 5);
        List<String> words = List.of("áo", "giày", "mũ", "balo", "khăn");

        //1.1
        for (String word : words) {
            System.out.println("Item: " + word);
        }

        //1.2
        long listTotal = 0;
        for (Integer number : numbers) {
            listTotal += number;
        }
        System.out.println("Sum: " + listTotal);

        //1.3
        long count = 0;
        for (Integer bigNumber : numbers) {

            if (bigNumber > 50) {
                count++;
            }
        }
        System.out.println("number of number > 50 : " + count);
        //1.4
        String starter = "";
        long maxL = 0;
        for (String word : words) {

            if (word.length() > maxL) {
                maxL = word.length();
                starter = word;
            }
        }
        System.out.println(starter);

        //Level 2
        //2.1
        List<String> votes = List.of("An", "Binh", "An", "Chi", "An", "Binh");
        Map<String, Integer> votesByName = new HashMap<>();

        for (String name : votes) {
            int current = votesByName.getOrDefault(name, 0);
            int updated = current + 1;
            votesByName.put(name, updated);

        }
        System.out.println(votesByName);

        //2.2
        List<String> buyers = List.of("An", "Binh", "An", "Chi", "Binh");
        List<Integer> amounts = List.of(100, 50, 200, 80, 30);
        Map<String, Integer> buyerSpend = new HashMap<>();

        for (int i = 0; i < buyers.size(); i++) {
            String buyer = buyers.get(i);
            int amount = amounts.get(i);
            int current = buyerSpend.getOrDefault(buyer, 0);
            int updated = current + amount;
            buyerSpend.put(buyer, updated);
        }

        System.out.println(buyerSpend);

        //2.3
        for (Map.Entry<String, Integer> entry : buyerSpend.entrySet()) {
            System.out.println(entry.getKey() + " spent " + entry.getValue());
        }

        //Level 3
        //3.1

        numbers.stream()
                .filter(n -> n > 50)
                .forEach(n -> System.out.println(n));

        //3.2
        int total = numbers.stream()
                .mapToInt(n -> n)
                .sum();
        System.out.println(total);

        //3.3
        long countNow = numbers.stream()
                .filter(n -> n > 50)
                .count();
        System.out.println(countNow);

        //3.4
        Map<String, Long> votesByName2 = votes.stream()
                .collect(Collectors.groupingBy(v -> v, Collectors.counting()));
        System.out.println(votesByName2);
    }
}
