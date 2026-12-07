package me.nobugs.lesson.homeWork8.StreamApiTask3.task4;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> names = List.of("Анна", "Борис", "Вера", "Богдан");

        String first = names.stream()
                .filter(s -> s.startsWith("Б"))
                .findFirst()
                .orElse("не найдено");

        System.out.println(first);
    }
}
