package me.test11;

import java.util.ArrayList;
import java.util.Collection;

public class Test5 {
    public static void main(String[] args) {
        Collection<String> names = new ArrayList<>();

        names.add("Alex");
        names.add("Anna");
        names.add("Bob");

        System.out.println(names.size());

        names.remove("Anna");

        System.out.println(names.contains("Anna"));
        System.out.println(names.size());

        names.clear();

        System.out.println(names.isEmpty());
    }
}
