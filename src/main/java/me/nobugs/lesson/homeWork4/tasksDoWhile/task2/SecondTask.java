package me.nobugs.lesson.homeWork4.tasksDoWhile.task2;

import java.util.Scanner;

public class SecondTask {
    public static void main(String[] args) {
        checkPassword();

    }

    public static void checkPassword() {
        Scanner scanner = new Scanner(System.in);

        String password;

        do {
            System.out.print("Введите пароль: ");
            password = scanner.nextLine();
        } while (!password.equals("123456"));
        System.out.print("Доступ разрешен!");

    }

}