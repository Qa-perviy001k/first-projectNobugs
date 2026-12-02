package me.nobugs.lesson.homeWork6.task1ArrayList.task3;

import java.util.*;

public class ThirdTask2 {
    public static void main(String[] args) {

        var list = new ArrayList<>(Arrays.asList("Гарикоман","Бурикоманагин"));

        String longest = list.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse("asklskdlskds");

        System.out.println(longest);
    }
}
