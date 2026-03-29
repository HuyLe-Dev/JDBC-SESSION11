package com.example.exercise06;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Dùng Interface làm kiểu khai báo (Đa hình)
        ProductProcessor processor = new ProductProcessorImpl();

        // List.of() (Java 9+) tạo ra một danh sách Bất biến (Immutable List).
        // Tương đương const products = Object.freeze([...]) trong JS.
        var products = List.of(
                new Product("Bàn phím cơ", 85.0),
                new Product("Chuột Logitech", 45.0),
                new Product("Màn hình Dell", 250.0),
                new Product("Tai nghe Sony", 120.0));

        System.out.println("=== 1. KIỂM TRA SẢN PHẨM ĐẮT TIỀN (> 100) ===");
        if (processor.hasExpensiveProduct(products)) {
            System.out.println("=> Đã tìm thấy các sản phẩm đắt tiền:");
            // Sử dụng Predicate trong hàm filter để lọc
            products.stream()
                    .filter(p -> p.getPrice() > 100)
                    .forEach(System.out::println);
        } else {
            System.out.println("=> Không có sản phẩm đắt tiền.");
        }

        System.out.println("\n=== 2. TÍNH TỔNG GIÁ TRỊ ===");
        double totalValue = processor.calculateTotalValue(products);
        System.out.printf("=> Tổng giá trị toàn bộ sản phẩm: %.2f%n", totalValue);

        System.out.println("\n=== 3. IN DANH SÁCH TẤT CẢ SẢN PHẨM ===");
        // Gọi static method trực tiếp từ Interface
        ProductProcessor.printProductList(products);
    }
}
