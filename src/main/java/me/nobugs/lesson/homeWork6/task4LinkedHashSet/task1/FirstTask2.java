package me.nobugs.lesson.homeWork6.task4LinkedHashSet.task1;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class FirstTask2 {
    public static void main(String[] args) {
        Set<String> list = new LinkedHashSet<>(List.of("Паятора","Асоламала","Балекум","Салекум"));

        for (String s: list) {
            System.out.println(s);
        }
    }
}
