package me.nobugs.lesson.homeWork12.complex_task5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InventoryService {
    private Map<String, List<Product>> products = new HashMap<>();
    private boolean isInventoryOpen = true;

    public void setInventoryOpen(boolean open) {
        isInventoryOpen = open;
    }

    public synchronized void addProduct(Product product) {
        if (!isInventoryOpen) {
            return;
        }
        if (!products.containsKey(product.getCategory())) {
            products.put(product.getCategory(), new ArrayList<>());
        }
        products.get(product.getCategory()).add(product);
    }

    public synchronized Product getProduct(String category) throws OutOfStockException {
        List<Product> list = products.getOrDefault(category, new ArrayList<>());
        if (list.isEmpty()) {
            throw new OutOfStockException("Out of stock: " + category);
        }
        return list.remove(0);
    }

    public synchronized List<Product> getByCategory(String category) {
        return products.values().stream()
                .flatMap(list -> list.stream())
                .filter(product -> product.getCategory().equals(category))
                .toList();
    }

    public synchronized List<Product> filterByPrice(double min, double max) {
        return products.values().stream()
                .flatMap(list -> list.stream())
                .filter(product ->  product.getPrice() >= min && product.getPrice() <= max)
                .toList();
    }
}
