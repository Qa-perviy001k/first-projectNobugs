package me.nobugs.lesson.homeWork4.tasksIfElse.task6;

import java.util.Scanner;

public class SixthTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите оценку: ");
        int points = scanner.nextInt();
        gradePoints(points);

        scanner.close();

    }
    public static void gradePoints(int points) {
        if (points <= 0) {
            System.out.println("Оценка не может быть 0, или отрицательной.");
        } else if (points >= 90) {
            System.out.print("Отлично.");
        } else if (points >= 75) {
            System.out.print("Хорошо.");
        } else if (points >= 60) {
            System.out.print("Удовлетворительно.");
        } else {
            System.out.print("Неудовлетворительно.");
        }
    }
}
