package me.test11;

import java.util.Iterator;
import java.util.List;


public class Test {
    public static void main(String[] args) {
        Iterator<String> it = Test.iterator();

        while (it.hasNext()) {
            String city = it.next();
            System.out.println(city);

        }

    }

    private static Iterator<String> iterator() {
        List<String> cities = List.of("Samara","Moscow","Kazan");
        return cities.iterator();
    }
}
