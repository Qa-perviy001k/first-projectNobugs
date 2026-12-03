package me.nobugs.lesson.practice_9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamExecutionOrder {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Анна", "Борис", "Владимир");

        Stream<String> stream = names.stream()
                .map(name -> {
                    System.out.println("map: " + name);
                    return name.toUpperCase();
                })
                .filter(name -> {
                    System.out.println("filter: " + name);
                    return name.length() > 5;
                });
        System.out.println("Стрим создан, но операции не выполненыв");

        stream.forEach(name -> System.out.println("forEach: " + name));

    }
}
