package me.nobugs.lesson.homeWork8.StreamApiTask2.task1;

import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<String> words = List.of("кот", "собака", "дом", "телефон");

        List<String> longWords = words.stream()
                .filter(w -> w.length() > 5)
                .collect(Collectors.toList());
        System.out.println(longWords);
    }
}
