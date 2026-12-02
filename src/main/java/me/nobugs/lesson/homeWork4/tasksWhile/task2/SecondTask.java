package me.nobugs.lesson.homeWork4.tasksWhile.task2;

import java.util.Scanner;

public class SecondTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число: ");
        int n = scanner.nextInt();

        outputOfEvenNumbers(n);

        scanner.close();

    }

    public static void outputOfEvenNumbers(int n) {
        if (n < 0) {
            System.out.print("Число не может быть отрицательным.");
        }
        int i = 1;
        while (i <= n) {
            if (i % 2 == 0) {
                System.out.println("Четные числа: " + i);
            }
            i++;
        }

    }
}