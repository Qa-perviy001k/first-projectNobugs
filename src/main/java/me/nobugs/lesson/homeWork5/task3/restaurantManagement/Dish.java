package me.nobugs.lesson.homeWork5.task3.restaurantManagement;

public abstract class Dish {
    abstract void ShowCharacteristics();

    public String toString() {
        return getClass().getSimpleName();
    }
}
