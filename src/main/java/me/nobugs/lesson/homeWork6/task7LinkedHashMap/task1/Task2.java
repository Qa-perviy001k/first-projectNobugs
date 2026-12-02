package me.nobugs.lesson.homeWork6.task7LinkedHashMap.task1;

import java.util.LinkedHashMap;
import java.util.Map;

public class Task2 {
    static void main(String[] args) {
        Map<String,Integer> element = new LinkedHashMap<>();

        element.put("Молоко",25);
        element.put("Крекер",35);
        element.put("Овощи",45);
        element.put("Морковь",55);
        element.put("Сухофруткы",66);

        for (String name: element.keySet()) {
            System.out.println(name + " - " + element.get(name));
        }
    }
}
