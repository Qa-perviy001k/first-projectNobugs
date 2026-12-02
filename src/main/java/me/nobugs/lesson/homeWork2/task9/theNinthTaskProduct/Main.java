package me.nobugs.lesson.homeWork2.task9.theNinthTaskProduct;

public class Main {
    public static void main(String[] args) {
        Product p = new Product("Ручка",70.40);
        p.setPrice(600);
        p.printIfo();
        p.applyDiscount(67);
        p.printIfo();
    }
}
