package me.nobugs.lesson.practice_6;

import java.util.LinkedList;
import java.util.List;

public class List2 {
    public static void main(String[] args) {

        // Создаем список задач на основе LinkedList
        List<String> tasks = new LinkedList<>();

        // Добавляем задачи в конец списка
        tasks.add("Обычная задача 1");
        tasks.add("Обычная задача 2");

        // Вставляем срочную задачу в начало (индекс 0)
        tasks.add(0,"Срочная задача");
        System.out.println(tasks);

    }

    public static class Node<E>{

        E item; // Сам элемент
        Node<E> next; // Ссылка на следующий
        Node<E> prev; // Ссылка на предыдущий

    }
}
