package me.nobugs.lesson.homeWork5.task5.farm;

public class Cow extends Animal implements Milkable {
    @Override
    void makeEat() {
        System.out.println("Лог: ест сено!");
    }

    @Override
    public void extractMilk() {
        System.out.println("Лог: дает молоко!");
    }
}
