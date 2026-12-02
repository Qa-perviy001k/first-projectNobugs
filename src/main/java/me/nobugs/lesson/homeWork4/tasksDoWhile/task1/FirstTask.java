package me.nobugs.lesson.homeWork4.tasksDoWhile.task1;

import java.util.Scanner;

public class FirstTask {
    public static void main(String[] args) {
        positiveNumber();

    }

    public static void positiveNumber() {
        Scanner scanner = new Scanner(System.in);
        int number;
        do {
            System.out.print("Введите число: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Это не число! Попробуйте еще раз: ");
                scanner.nextLine();
            }
            number = scanner.nextInt();
        }while (number <= 0);

        System.out.print("Ваше число положительное: " + number);
        scanner.close();

    }
}
