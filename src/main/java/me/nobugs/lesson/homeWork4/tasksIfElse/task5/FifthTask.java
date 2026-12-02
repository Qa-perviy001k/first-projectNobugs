package me.nobugs.lesson.homeWork4.tasksIfElse.task5;

import java.util.Scanner;

public class FifthTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите возраст, для отображения скидки: ");
        int age = scanner.nextInt();
        checkDiscount(age);

        scanner.close();


    }
    public static void checkDiscount(int age) {
        if (age <= 0) {
            System.out.print("Возраст меньше 0, равен, или отрицательный.");
        } else if (age <= 18) {
            System.out.print("Ваша скидка: 25%");
        } else if (age >= 65) {
            System.out.print("Ваша скидка: 30%");
        } else {
            System.out.print("Вам скидка не положена.");
        }
    }
}
