package me.nobugs.lesson.homeWork6.task2LinkedList.task5;

import java.util.LinkedList;

public class FifthTask2 {
    static void main(String[] args) {
        var number = new LinkedList<String>();


        number.add("Валерой");
        number.add("Гомер");
        number.add("Бахтион");
        number.add("Рахомбэк");

        var iterator = number.listIterator();

        System.out.println("Вперед: ");
        iterator.forEachRemaining(System.out::println);

        System.out.println("Назад: ");
        while (iterator.hasPrevious()) {
            System.out.println(iterator.previous());
        }

    }
}
