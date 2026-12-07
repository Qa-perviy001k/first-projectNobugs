package me.nobugs.lesson.homeWork8.StreamApiTask4.task1;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<String> words = List.of("арбуз", "банан", "апельсин", "виноград", "брусника");

        Map<Character, List<String>> byLetter = words.stream()
                .collect(Collectors.groupingBy(s -> s.charAt(0)));

        System.out.println(byLetter);
    }
}
