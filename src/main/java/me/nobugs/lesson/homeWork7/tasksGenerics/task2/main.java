package me.nobugs.lesson.homeWork7.tasksGenerics.task2;

public class main {
    public static void main(String[] args) {
        Integer[] numbers = {1, 2, 3};
        String [] words = {"a","b","c"};
        printArray(numbers);
        printArray(words);

    }

    public static <T> void printArray(T[] array) {
        for (T item : array) {
            System.out.println(item);
        }
    }

}
