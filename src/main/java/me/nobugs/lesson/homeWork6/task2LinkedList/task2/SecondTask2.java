package me.nobugs.lesson.homeWork6.task2LinkedList.task2;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class SecondTask2 {
    public static void main(String[] args) {
        Queue<String> stack = new LinkedList<>();

        stack.offer("Первая задача");
        stack.offer("Вторая задача");
        stack.offer("Третья задача");

        while (!stack.isEmpty()) {
            String currentTask = stack.poll();
            System.out.println(STR."Выполняется: \{currentTask}");

        }
    }
}
