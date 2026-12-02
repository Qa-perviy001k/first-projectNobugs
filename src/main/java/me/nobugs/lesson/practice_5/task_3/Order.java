package me.nobugs.lesson.practice_5.task_3;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class Order {
    private List<Product> products;
    private List<Discountable> discounts;

    public Order() {
        this.discounts = new LinkedList<>();
        this.products = new LinkedList<>();
    }

    public void addProduct(Product product) {
        this.products.add(product);
    }


    public void addProducts(List<Product> products) {
        this.products.addAll(products);
    }

    public void addDiscount(Discountable discountable) {
        this.discounts.add(discountable);
    }


    public void addDiscounts(List<Discountable> discounts) {
        this.discounts.addAll(discounts);
    }

    public double calculateTotalPrice() {
        double totalProductSum = products.stream().mapToInt(Product::getPrice).sum();

        for (Discountable discount : discounts) {
            totalProductSum = totalProductSum - discount.discount(totalProductSum);
        }

        return totalProductSum;
    }
}

