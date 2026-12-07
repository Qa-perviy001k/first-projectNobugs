package me.nobugs.lesson.homeWork8.StreamApiTask3.task2;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(7, 42, -3, 15, 0);

        int min = numbers.stream()
                .min(Integer::compare)
                .orElseThrow();
        System.out.println(min);
    }
}
