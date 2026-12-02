package me.nobugs.lesson.homeWork5.task4.aquarium;

public abstract class Creature {
    public abstract void makeMove();

    public String toString() {
        return getClass().getSimpleName();
    }
}
