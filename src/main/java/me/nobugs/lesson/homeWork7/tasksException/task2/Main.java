package me.nobugs.lesson.homeWork7.tasksException.task2;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println(divide(10,4));
            System.out.println(divide(10,0));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }

    public static double divide(int a, int b) {
       if (b == 0) {
           throw new ArithmeticException("На ноль делить нельзя!");
        }
       return (double) a / b;
    }
}