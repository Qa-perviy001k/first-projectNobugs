package me.nobugs.lesson.homeWork8.StreamApiTask3.task3;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        int sum = numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();

        int sum2 = numbers.stream().reduce(0, Integer::sum);

        System.out.println(sum);
        System.out.println(sum2);

    }
}
