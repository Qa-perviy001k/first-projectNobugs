package me.nobugs.lesson.homeWork5.task3.restaurantManagement;

public class Drink extends Dish {
    private double volume;

    public Drink(double volume) {
        this.volume = volume;
    }

    public double getVolume() {
        return volume;
    }

    @Override
    void ShowCharacteristics() {
        System.out.println("Лог: объем напитка: " + this.volume);
    }
}
