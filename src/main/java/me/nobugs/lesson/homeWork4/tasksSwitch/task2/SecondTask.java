package me.nobugs.lesson.homeWork4.tasksSwitch.task2;

import java.util.Scanner;

public class SecondTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите день недели: ");
        int day = scanner.nextInt();
        System.out.println(priceTicketDay(day));

        scanner.close();

    }

    public static String priceTicketDay(int day) {
        switch (day) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5: return "300 рублей";
            case 6:
            case 7: return "450 рублей";
            default:
                System.out.print("Несуществующий день недели.");
        }
        return null;
    }
}
