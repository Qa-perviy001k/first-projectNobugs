package me.nobugs.lesson.homeWork8.intarfacesLambdaTask1.task4;

import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        Function<String, Integer> length = s -> s.length();

        System.out.println(length.apply("Привет"));

    }
}
