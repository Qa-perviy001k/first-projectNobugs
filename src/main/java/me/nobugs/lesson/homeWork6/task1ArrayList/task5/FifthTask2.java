package me.nobugs.lesson.homeWork6.task1ArrayList.task5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class FifthTask2 {
    public static void main(String[] args) {
        var sum = new ArrayList<>(Arrays.asList(1,2,4,5,6,7,8,9,10));

        int sum2 = Collections.max(sum);

        System.out.println(sum2);
    }
}
