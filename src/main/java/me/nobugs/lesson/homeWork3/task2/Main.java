package me.nobugs.lesson.homeWork3.task2;

public class Main {
    public static void main(String[] args) {

        double area = MathConstants.calculateCircleArea(21);
        System.out.println("Площадь круга: " + area);

        double circumference = MathConstants.calculateCircumference(21);
        System.out.println("Длина окружности: " + circumference);

        double growth = MathConstants.calculateExponentialGrowth(100,0.05,10);
        System.out.println("Экплгциальный рост: " + growth);
    }

    }

