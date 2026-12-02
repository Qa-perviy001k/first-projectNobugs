package me.nobugs.lesson.practice_5.task_3;

public class PhysicalProduct extends Product {
    private int weight;


    public PhysicalProduct(String title,int price, int weight) {
        super(price, title);
        this.weight = weight;
    }
}
