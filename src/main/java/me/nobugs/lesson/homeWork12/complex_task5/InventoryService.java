package me.nobugs.lesson.homeWork12.complex_task5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InventoryService {
    private final Map<String, List<Product>> products = new HashMap<>();
    private boolean isInventoryOpen = true;

    public synchronized void setInventoryOpen(boolean open) {
        isInventoryOpen = open;
    }

    public synchronized void addProduct(Product product) {
        if (!isInventoryOpen) {
            return;
        }
        products.computeIfAbsent(product.getCategory(), c -> new ArrayList<>()).add(product);
    }

    public synchronized Product getProduct(String category) throws OutOfStockException {
        List<Product> list = products.getOrDefault(category, new ArrayList<>());
        if (list.isEmpty()) {
            throw new OutOfStockException("Out of stock: " + category);
        }
        return list.remove(0);
    }

    public synchronized List<Product> getByCategory(String category) {
        return products.getOrDefault(category, List.of()).stream()
                .toList();
    }

    public synchronized List<Product> filterByPrice(double min, double max) {
        return products.values().stream()
                .flatMap(list -> list.stream())
                .filter(product ->  product.getPrice() >= min && product.getPrice() <= max)
                .toList();
    }
}
