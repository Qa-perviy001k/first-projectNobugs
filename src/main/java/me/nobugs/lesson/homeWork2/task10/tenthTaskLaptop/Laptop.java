package me.nobugs.lesson.homeWork2.task10.tenthTaskLaptop;

public class Laptop {
    String brand;
    double price;

    Laptop(String someBrand, double somePrice) {
        this.brand = someBrand;
        this.price = somePrice;
    }

    String getBrand() {
        return this.brand;
    }

    double getPrice() {
        return this.price;
    }

    void setBrand(String newBrand) {
        this.brand = newBrand;
    }

    void setPrice(double newPrice) {
        this.price = newPrice;
    }

    void printIfo() {
        System.out.println("Ноутбук: " + this.brand + "\nЦена: " + this.price);
    }
}
