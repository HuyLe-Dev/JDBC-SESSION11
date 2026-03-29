package com.example.exercise06;

import java.util.List;

public interface ProductProcessor {
    // 1. Abstract Method: Các class implement BẮT BUỘC phải viết lại logic cho hàm
    // này.
    double calculateTotalValue(List<Product> products);

    // 2. Default Method (Java 8+): Có sẵn logic thực thi.
    // Các class implement CÓ THỂ dùng luôn hoặc ghi đè (override) nếu muốn.
    default boolean hasExpensiveProduct(List<Product> products) {
        // anyMatch nhận vào 1 Predicate: p -> p.getPrice() > 100
        return products.stream()
                .anyMatch(p -> p.getPrice() > 100);
    }

    // 3. Static Method (Java 8+): Hàm tiện ích gắn chặt với Interface.
    // Gọi qua Interface (ProductProcessor.printProductList), không gọi qua
    // instance.
    static void printProductList(List<Product> products) {
        if (products == null || products.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        // for-each method kết hợp với Method Reference (System.out::println)
        products.forEach(System.out::println);
    }
}
