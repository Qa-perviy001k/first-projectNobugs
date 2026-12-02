package me.nobugs.lesson.homeWork5.task7.amusementPark;

public abstract class Attraction {
    abstract void service();

    @Override
    public String toString() {
       return getClass().getSimpleName();
    }
}
