package me.nobugs.lesson.practice_5.task_5;

public class Cat extends Pet implements Playable {
    @Override
    void eat() {
        System.out.println("Кошка ест влажный корм");
    }

    @Override
    public void play() {
        System.out.println("Кошка играет с мышкой");
    }
}
