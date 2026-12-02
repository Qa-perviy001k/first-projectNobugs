package me.nobugs.lesson.homeWork4.tasksWhile.task1;

import java.util.Scanner;

public class FirstTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число: ");
        int n = scanner.nextInt();

        int result = checkFactorial(n);
        System.out.println("Результат: " + result);


        scanner.close();

    }

    public static int checkFactorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Не может быть отрицательным.");
        }
        int result = 1;
        int i = 1;
        while (i <= n) {
            result *= i;
            i ++;
        }
        return result;
    }

}