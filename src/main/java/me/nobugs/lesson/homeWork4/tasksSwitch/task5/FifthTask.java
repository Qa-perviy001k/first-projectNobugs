package me.nobugs.lesson.homeWork4.tasksSwitch.task5;

import java.util.Scanner;

public class FifthTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите первое число: ");
        double num1 = scanner.nextDouble();

        System.out.print("Введите действие: (оператор +, -, *, /) ");
        String action = scanner.next();

        System.out.print("Введите второе число: ");
        double num2 = scanner.nextDouble();

        calculate(num1, num2, action);

    }

    public static void calculate(double num1, double num2, String action) {
        double result;
        switch (action) {
            case "+":
                result = num1 + num2;
                System.out.print("Результат: " + result);
                break;
            case "-":
                result = num1 - num2;
                System.out.print("Результат: " + result);
                break;
            case "*":
                result = num1 * num2;
                System.out.print("Результат: " + result);
                break;
            case "/":
                if (num2 == 0) {
                    System.out.print("Деление на 0 запрещено!");
                }
                result = num1 / num2;
                System.out.print("Результат: " + result);
                break;
            default:
                System.out.print("Такой операции нет.");

        }
    }
}
