package me.nobugs.lesson.homeWork8.streamApiTask3.task5;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 3, 5, 8, 9);

        boolean hasEven = numbers.stream()
                .anyMatch(n -> n % 2 == 0);
        System.out.println(hasEven);
    }
}
