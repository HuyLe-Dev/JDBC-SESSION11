package com.example.exercise04;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductManager {
    private final Map<String, Product> productMap = new HashMap<>();

    public void addProduct(Product product) {
        productMap.put(product.getId(), product);
    }

    public boolean updateProduct(String id, String newName, double newPrice) {
        if (productMap.containsKey(id)) {
            var product = productMap.get(id);
            product.setName(newName);
            product.setPrice(newPrice);
            return true;
        }
        return false;
    }

    public boolean deleteProduct(String id) {
        return productMap.remove(id) != null;
    }

    public List<Product> getAllProducts() {
        return productMap.values().stream().toList();
    }

    public List<Product> filterByPriceGreaterThan(double price) {
        return productMap.values().stream()
                .filter(p -> p.getPrice() > price)
                .toList();
    }

    public double calculateTotalValue() {
        return productMap.values().stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }
}
