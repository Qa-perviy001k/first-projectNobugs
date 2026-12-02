package me.nobugs.lesson.homeWork6.task1ArrayList.task2;

import java.util.ArrayList;
import java.util.Arrays;

public class SecondTask2 {
    public static void main(String[] args) {
        var numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8));

        for (Integer number: numbers) {
            if (number % 2 == 0) {
                System.out.println(number);
            }
        }

    }
}
