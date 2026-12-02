package me.nobugs.lesson.homeWork2.task9.theNinthTaskProduct;

public class Product {
    String name;
    double price;

    Product(String someName, double somePrice) {
        this.name = someName;
        this.price = somePrice;
    }

    String getName() {
        return this.name;
    }

    double getPrice() {
        return this.price;
    }

    void setPrice(double newPrice) {
        this.price = newPrice;
    }

    public double applyDiscount(int discount) {
        return price = price - (price * discount / 100);
    }

    void printIfo() {
        System.out.println("Название товара: " + this.name + "\nЦена: " + this.price);
    }
}
