package me.nobugs.lesson.practice_5.task_6;

import java.util.Date;

public class MainCourse extends Dish {
    private int temperature;

    public MainCourse(int temperature) {
        this.temperature = temperature;
    }

    public int getTemperature() {
        return temperature;
    }

    @Override
    void ShowCharacteristics() {
        System.out.println("Температура горячего блюда: " + this.temperature);
    }
}
