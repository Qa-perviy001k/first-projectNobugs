package me.nobugs.lesson.practice_5.task_5;

public class Dog extends Pet implements Walkable {
    @Override
    void eat() {
        System.out.println("Собака грызет кость");
    }

    @Override
    public void walk() {
        System.out.println("Собака гулят");
    }
}
