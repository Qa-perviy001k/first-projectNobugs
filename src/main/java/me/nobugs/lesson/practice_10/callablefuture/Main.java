package me.nobugs.lesson.practice_10.callablefuture;

public class Main {
    public static void main(String[] args) {

        Runnable task = () -> {
            System.out.println("Task");
        };

        task.run();
        System.out.println("Main");
    }
}
