package me.nobugs.lesson.homeWork5.task5.farm;

public class Chicken extends Animal implements EggLaying {
    @Override
    void makeEat() {
        System.out.println("Лог: клюет зерно!");
    }

    @Override
    public void laysEggs() {
        System.out.println("Лог: несет яйца!");
    }
}
