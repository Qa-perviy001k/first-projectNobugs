package me.nobugs.lesson.homeWork6.task2LinkedList.task3;

import java.util.LinkedList;
import java.util.Queue;

public class ThirdTask2 {
    public static void main(String[] args) {
        var list = new LinkedList<String>();

        list.add("Повар");
        list.add("Говар");

        if (!list.isEmpty()) {
            System.out.println(list.getFirst());
            System.out.println(list.getLast());
        }
    }
}
