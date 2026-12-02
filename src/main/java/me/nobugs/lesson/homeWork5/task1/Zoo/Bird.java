package me.nobugs.lesson.homeWork5.task1.Zoo;

public class Bird extends Animal{
    @Override
    public void makeSound() {
        System.out.println("Птичка издает звук: Чирикает");
    }

    @Override
    public void act() {
        System.out.println("Птичка выполняет действие: Летает");

    }
}
