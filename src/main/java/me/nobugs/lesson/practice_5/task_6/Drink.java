package me.nobugs.lesson.practice_5.task_6;

public class Drink extends Dish{
    private int volume;

    public Drink(int value) {
        this.volume = value;
    }

    public int getValue() {
        return volume;
    }

    @Override
    void ShowCharacteristics() {
        System.out.println("Объем напитка " + this.volume);

    }
}
