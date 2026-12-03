package me.nobugs.lesson.homeWork7.tasksGenerics.task3;

public class Main {
        public static void main(String[] args) {
            Pair<String, Integer> pair = new Pair<>("Возраст", 30);
            System.out.println(pair.getFirst() + ": " + pair.getSecond());
            pair.setSecond(31);
            System.out.println(pair.getFirst() + ": "+ pair.getSecond());
        }
    }
