package me.nobugs.lesson.practice_5.task_3;

public abstract class Product {
    private String title;
    private int price;

    public Product(int price, String title) {
        this.price = price;
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public int getPrice() {
        return price;
    }
}
