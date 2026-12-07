package me.nobugs.lesson.homeWork8.intarfacesLambdaTask1.task1;

public class Main {
    public static void main(String[] args) {
        MathOperation add = (a, b) -> a + b;
        MathOperation subtract = (a, b) -> a - b;
        MathOperation multiply = (a, b) -> a * b;
        MathOperation divide = (a, b) -> {
            if (b == 0) {
                throw new ArithmeticException("На ноль делеить нельзя!");
            }
            return a / b;
        };

        System.out.println(add.operate(10,5));
        System.out.println(subtract.operate(10,5));
        System.out.println(multiply.operate(10,5));
        System.out.println(divide.operate(10,5));


    }
}
