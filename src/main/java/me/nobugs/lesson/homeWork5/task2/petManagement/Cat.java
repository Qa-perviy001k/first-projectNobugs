package me.nobugs.lesson.homeWork5.task2.petManagement;

public class Cat extends Pet implements Playable {
    @Override
    void eat() {
        System.out.println("Лог: кошка ест влажный корм!");
    }

    @Override
    public void play() {
        System.out.println("Лог: кошка играет!");
    }
}
