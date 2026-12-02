package me.nobugs.lesson.homeWork4.tasksSwitch.task3;

import java.util.Scanner;

public class ThirdTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите оценку: ");
        int grade = scanner.nextInt();
        gradeOfLetters(grade);


        scanner.close();
    }

    public static void gradeOfLetters(int grade) {
        String letters = "";
        switch (grade / 10) {
            case 10:
            case 9:
                letters = "A";
                break;
            case 8:
                letters = "B";
                break;
            case 7:
                letters = "C";
                break;
            case 6:
                letters = "D";
                break;
            default:
                letters = "F";
        }
        System.out.println(letters);
    }
}