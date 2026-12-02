package me.nobugs.lesson.homeWork6.task2LinkedList.task1;

import java.util.LinkedList;
import java.util.List;

public class FirstTask2 {
    public static void main(String[] args) {

        var list = new LinkedList<>(List.of("Весна","Осень","Зима"));

        list.add("Лето");
        list.remove("Осень");

        for (String l: list){
            System.out.println(l);
        }
    }
}
