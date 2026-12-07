package me.nobugs.lesson.homeWork8.intarfacesLambdaTask1.task5;

import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {
        Consumer<String> print = System.out::println;

        print.accept("Привет");
    }
}
