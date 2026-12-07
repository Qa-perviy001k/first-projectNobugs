package me.nobugs.lesson.homeWork8.streamApiTask2.task2;

import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(3, 5, 10, 12, 15, 22, 25);

        List<Integer> result = numbers.stream()
                .filter(n -> n % 5 == 0)
                .collect(Collectors.toList());
        System.out.println(result);
    }
}
