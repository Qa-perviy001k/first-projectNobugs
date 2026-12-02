package me.nobugs.lesson.homeWork5.task5.farm;

public abstract class Animal {
    abstract void makeEat();

    public String toString() {
        return getClass().getSimpleName();
    }
}
