package me.nobugs.lesson.homeWork8.streamApiTask4.task3;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(2,4,6,9);

        double avg = numbers.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0);

        System.out.println(avg);

    }
}
