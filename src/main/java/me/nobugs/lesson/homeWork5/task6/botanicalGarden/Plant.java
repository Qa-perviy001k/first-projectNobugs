package me.nobugs.lesson.homeWork5.task6.botanicalGarden;

public abstract class Plant {
    abstract void care();

    @Override
    public String toString() {
        return getClass().getSimpleName();
    }
}
