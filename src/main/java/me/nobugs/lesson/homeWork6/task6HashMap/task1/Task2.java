package me.nobugs.lesson.homeWork6.task6HashMap.task1;
import java.util.HashMap;
import java.util.Map;


public class Task2 {
    static void main(String[] args) {
        Map<String,Integer> people = new HashMap<>();

        people.put("Борис", 12);
        people.put("Гарик", 15);
        people.put("Мороз", 25);
        people.put("Лародок", 35);

        for (Map.Entry<String,Integer> entry: people.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
}
