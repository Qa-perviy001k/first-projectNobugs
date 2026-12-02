package me.nobugs.lesson.homeWork4.tasksSwitch.task4;

import java.util.Scanner;

public class FourthTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Напишите команду: ");
        String decodingText = scanner.nextLine();
        textCommand(decodingText);

        scanner.close();
    }

    public static void textCommand(String decodingText) {
        String normalizedCommand = decodingText.trim().toLowerCase();
        switch (normalizedCommand) {
            case "start":
                System.out.print("Сервер запустился.");
                break;
            case "stop":
                System.out.print("Сервер остановлен.");
                break;
            case "restart":
                System.out.print("Сервер перезагружен.");
                break;
            case "status":
                System.out.print("Ошибок нет.");
                break;
            default:
                System.out.print("Такой команды нет.");
                break;
        }
    }
}
