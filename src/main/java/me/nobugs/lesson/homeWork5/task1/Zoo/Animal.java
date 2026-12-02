package me.nobugs.lesson.homeWork5.task1.Zoo;

public abstract class Animal {
    public abstract void makeSound();
    public abstract void act();

    public String toString() {
        return getClass().getSimpleName();
    }
}
