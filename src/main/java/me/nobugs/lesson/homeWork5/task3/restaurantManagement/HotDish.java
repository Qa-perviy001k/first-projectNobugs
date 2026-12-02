package me.nobugs.lesson.homeWork5.task3.restaurantManagement;

public class HotDish extends Dish {
    private double temperature;

    public HotDish(int temperature) {
        this.temperature = temperature;
    }

    public double getTemperature() {
        return temperature;
    }


    @Override
    void ShowCharacteristics() {
        System.out.println("Температура горячего блюда: " + this.temperature);
    }
}
