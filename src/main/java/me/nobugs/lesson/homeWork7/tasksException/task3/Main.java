package me.nobugs.lesson.homeWork7.tasksException.task3;

public class Main {
    public static void main(String[] args) {
        try {
            checkAge(-5);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
        try {
            checkAge(200);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }


    public static void checkAge (int age) throws InvalidAgeException {
        if (age < 0 || age > 150) {
            throw  new InvalidAgeException("Неверный возраст: " + age);
        }
        System.out.println("Возраст в порядке: " + age);
    }
}
