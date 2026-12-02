package me.nobugs.lesson.homeWork6.task5TreeSet.task1;

import java.util.LinkedHashSet;
import java.util.Set;

public class Task2 {
    static void main(String[] args) {
        Set<Integer> numbers = new LinkedHashSet<>();

        numbers.add(5);
        numbers.add(10);
        numbers.add(15);
        numbers.add(25);

        System.out.println(numbers);
    }
}
