package me.nobugs.lesson.homeWork6.task1ArrayList.task4;

import java.util.ArrayList;
import java.util.Arrays;

public class FourthTask2 {
    public static void main(String[] args) {
        var list = new ArrayList<>(Arrays.asList(50,50,50,50));

        int sum = list.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sum);
    }
}
