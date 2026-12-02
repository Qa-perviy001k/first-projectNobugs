package me.test11;

import java.util.ArrayList;
import java.util.List;

public class Test4 {
    static void main(String[] args) {
        List<String> users = new ArrayList<>();

        users.add("Alice");
        users.add("Bob");
        users.add("Charlie");

        System.out.println(users.get(1));
        System.out.println(users.size());
        System.out.println(users.contains("Alice"));

    }
}
