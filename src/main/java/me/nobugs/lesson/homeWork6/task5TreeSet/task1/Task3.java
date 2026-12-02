package me.nobugs.lesson.homeWork6.task5TreeSet.task1;

import java.util.Set;
import java.util.TreeSet;

public class Task3 {
    static void main(String[] args) {
        Set<Integer> number = new TreeSet<>();

        number.add(10);
        number.add(10);
        number.add(5);
        number.add(5);
        number.add(2);

        System.out.println(number);
    }
}
