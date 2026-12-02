package me.nobugs.lesson.homeWork6.task1ArrayList.task1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


/**
 * Создайте ArrayList из 5 чисел. Добавьте ещё одно число в конец. Выведите весь список.
 */

public class FirstTask2 {
    public static void main(String[] args) {

        var numbers = new ArrayList<>(Arrays.asList(10,20,30,40));

        numbers.add(50);

        System.out.println(numbers);
    }
}
