package me.nobugs.lesson.homeWork7.tasksException.task2;

public class main {
    public static void main(String[] args) {
        divide(10,0);
    }

    public static void divide(int a, int b) {
        try {
            System.out.println(a / b);
        } catch (ArithmeticException e) {
            System.out.println("На ноль делить нельзя!");
        }
    }
}