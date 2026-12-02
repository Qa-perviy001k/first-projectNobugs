package me.nobugs.lesson.homeWork6.task1ArrayList.task6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;


public class ArrayList2 {
    public static void main(String[] args) {
        var list = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 4, 5));

        list.add(6);

        System.out.println(list);

        ArrayList<Integer> listEvenOnly = new ArrayList<>();

        Iterator<Integer> iteratorForList = list.iterator();

        while (iteratorForList.hasNext()) {
            Integer currElement = iteratorForList.next();
            if (currElement % 2 == 1) {
                listEvenOnly.add(currElement);
            }
        }

        System.out.println(listEvenOnly);
    }

}