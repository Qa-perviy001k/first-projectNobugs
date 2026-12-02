package me.nobugs.lesson.homeWork6.task4LinkedHashSet.task1;

import java.util.LinkedHashSet;
import java.util.Set;

public class Task2 {
    static void main(String[] args) {
        Set<String> element = new LinkedHashSet<>();

        element.add("Молоко");
        element.add("Яблоко");
        element.add("Груша");
        element.add("Молоко");

        for (String l: element) {
            System.out.println(l);
        }
    }
}
