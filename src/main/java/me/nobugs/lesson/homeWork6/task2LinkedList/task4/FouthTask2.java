package me.nobugs.lesson.homeWork6.task2LinkedList.task4;

import java.math.BigDecimal;
import java.util.LinkedList;

public class FouthTask2 {
    static void main(String[] args) {
        var numbers = new LinkedList<Integer>();

        numbers.add(20);
        numbers.add(30);
        numbers.add(60);
        numbers.add(70);
        numbers.add(50);

        int sum = numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println(sum);
    }
}
