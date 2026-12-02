package me.nobugs.lesson.homeWork6.task3HashSet.task1;

import java.util.HashSet;
import java.util.List;

public class FirstTask2 {
    static void main(String[] args) {
        var numbers = new HashSet<Integer>(List.of(1,2,3,4,5,6));

        for (Integer num: numbers) {
            System.out.println(num);
        }
    }
}
