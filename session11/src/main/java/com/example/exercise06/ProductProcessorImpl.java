package com.example.exercise06;

import java.util.List;

public class ProductProcessorImpl implements ProductProcessor {
    @Override
    public double calculateTotalValue(List<Product> products) {
        // Tương đương array.reduce((sum, p) => sum + p.price, 0)
        return products.stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }
}
