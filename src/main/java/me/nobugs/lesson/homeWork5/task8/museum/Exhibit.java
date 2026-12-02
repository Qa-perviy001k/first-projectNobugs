package me.nobugs.lesson.homeWork5.task8.museum;

public abstract class Exhibit {
    abstract void showCharacteristic();

    @Override
    public String toString() {
        return getClass().getSimpleName();
    }
}
