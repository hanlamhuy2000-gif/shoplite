package com.shoplite.practice;

import com.shoplite.product.Product;

import java.util.HashMap;
import java.util.Map;

public class CartDrill {
    public static void main(String[] args) {
        CartDrill cart = new CartDrill();
        Product shirt = new Product("Áo thun", 250_000);
        cart.add(shirt, 2);
        cart.add(new Product("Áo thun", 250_000), 1);
        cart.add(new Product("Mũ", 120_000), 1);
        System.out.println(cart.lineCount() + " lines, subtotal " + cart.subtotal());
    }

    //step1: khai bao map voi product va integer?
    // stuck: <toi khong nho ccs buowcs de store>
    private final Map<Product, Integer> items = new HashMap<>();

    public void add(Product product, int quantity) {
        // kiểm tra: nếu số lượng nhập vào nhỏ hơn 1, báo lỗi
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity cant be lower than 1,got: " + quantity);
        }
        // kiểm tra: nếu sản phẩm trống thì báo lỗi
        if (product == null) {
            throw new IllegalArgumentException("product cant be blank");
        }
        // lấy số lượng sản phẩm hiện có, cho bằng biến current
        int current = items.getOrDefault(product, 0);
        // khai biến update = số lượng hiện có cộng luợng nhập vào
        int updated = current + quantity;
        //lưu số lượng mới
        items.put(product, updated);
    }

    public void remove(Product product) {
        // loại bỏ sản phẩm khỏi map
        items.remove(product);
    }

    public long subtotal() {
        //1. tạo biến total = 0
        long total = 0;
        //2.vòng lặp qua từng dòng trong giỏ:
        for (Map.Entry<Product, Integer> entry : items.entrySet()) {
            // lấy san phẩm và số lượng dòng này
            Product product = entry.getKey();
            int quantity = entry.getValue();
            // thực hiện phép tính và cộng dồn vào giá trị total

            total += quantity * product.getPrice();
        }
        // return giá trị cho người gọi
        return total;
    }

    public int lineCount() {
        // số loại sản phẩm
        return items.size();
    }
}
