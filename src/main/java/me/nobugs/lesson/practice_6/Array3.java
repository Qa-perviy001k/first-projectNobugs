package me.nobugs.lesson.practice_6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Array3 {
    public static void main(String[] args) {
        List<String> cities = new ArrayList<>();

        cities.add("Aruba");
        cities.add("Amserdam");
        cities.add("Paris");

        Iterator<String> it = cities.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }

        System.out.println(it.hasNext());
    }
}
