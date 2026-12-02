package me.nobugs.lesson.homeWork5.task2.petManagement;

public class Dog extends Pet implements Walkable {
    @Override
    void eat() {
        System.out.println("Лог: собака ест сухой корм!");

    }

    @Override
    public void walk() {
        System.out.println("Лог: собака гуляет!");
    }
}
