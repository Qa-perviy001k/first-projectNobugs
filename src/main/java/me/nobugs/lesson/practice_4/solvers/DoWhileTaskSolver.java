package me.nobugs.lesson.practice_4.solvers;

import java.util.Random;
import java.util.Scanner;
import java.util.SortedMap;

public class DoWhileTaskSolver {
    public static void main(String[] args) {
        // проверка метода по угадыванию рандомного числа
        // findNumber(7);

        // Проверка метода по поиску минимального введеного числа
        // findMin();

        // Проверка метода по введению пароля и логина
        checkCredentials();

    }
    public static void findNumber(int bound) {
        Scanner scanner = new Scanner(System.in);

        int random = new Random().nextInt();

        int number;
        do {
            System.out.print("Угадай число: ");
            number = scanner.nextInt();
        } while (number != random);
        System.out.println("Верно!");
    }

    public static void findMin() {
        Scanner scanner = new Scanner(System.in);

        int number;
        int min = 2147483647 ;
        do {
            System.out.print("Введите число: ");
            number = scanner.nextInt();
            if (number < min && number >= 0) min = number;
        } while (number >= 0);

        System.out.println("Минимальное число: " + min);
    }

    public static void checkCredentials() {
        Scanner scanner = new Scanner(System.in);

        String login;
        String password;

        do {
            System.out.print("Введите логин: ");
            login = scanner.nextLine();
            System.out.print("Введите пароль: ");
            password = scanner.nextLine();
        } while (!login.equals("admin") || !password.equals("123"));

        System.out.println("Доступ разрешен!");
    }
}
