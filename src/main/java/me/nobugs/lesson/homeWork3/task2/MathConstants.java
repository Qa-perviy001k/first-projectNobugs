package me.nobugs.lesson.homeWork3.task2;

public class MathConstants {
    static final double PI = 3.14159;
    static final double E = 2.71828;

    static double calculateCircleArea(double r) {
        return PI * (r * r);
    }

    static double calculateCircumference(double r) {
        return 2 * PI * r;
    }

    static double calculateExponentialGrowth(double initialValue, double rate, double time) {
        double result = initialValue * Math.exp(rate * time);
        return result;
    }
}