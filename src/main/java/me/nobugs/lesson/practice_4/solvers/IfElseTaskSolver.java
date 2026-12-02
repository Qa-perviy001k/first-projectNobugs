package me.nobugs.lesson.practice_4.solvers;

public class IfElseTaskSolver {
    public static void main(String[] args) {

        //Проверка метода определение возраста
        System.out.println(checkAge(7));
        System.out.println(checkAge(21));
        System.out.println(checkAge(71));

        // Проверка метода по нахождению макс среди 3 чисел
        System.out.println(checkMax(11,4,222 ));

        // Проверка метода четности
        System.out.println(checkParity(4));
        System.out.println(checkParity(7));

    }
    /**
     * Метод для проверки четности числа number
     *
     */
    public static String checkParity(int number) {
        // if - else
        // number % 2 == 0 -> Четное
        // number % 2 == 1 -> Нечетное
        // number = 2; -> 2 % 2 == 0 -> Четное
        // тгьиук = 7; -> 2 % 2 == 1 -> Нечетное
        // в методе должен быть один return

        String parity = "Нечетное";

        if (number % 2 == 0) {
            parity = "Четное";
        }
        return parity;
    }

    public static String checkAge(int age) {
        String ageDescription = "";
        if (age < 18) {
            ageDescription = "Несовершеннолетний";
        }
        if (age >= 18 && age <= 60) {
            ageDescription = "Взрослый";
        }
        if (age > 60) {
            ageDescription = "Пожилой";
        }
        return ageDescription;
    }

    public static int checkMax(int a, int b, int c) {
        int maxAB = b;
        if (a > b) {
            maxAB = a;
        }
        int max = maxAB;
        if (c > maxAB) {
            max = c;
        }
        return max;
    }
}
