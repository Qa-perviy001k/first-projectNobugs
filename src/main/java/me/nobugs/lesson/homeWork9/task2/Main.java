package me.nobugs.lesson.homeWork9.task2;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Thread threadA = new Thread(() -> printLetter("A"));
        Thread threadB = new Thread(() -> printLetter("B"));

        threadA.start();
        threadB.start();

        threadA.join();
        threadB.join();

    }

    private static void printLetter(String letter) {
        for (int i = 0; i < 5; i++) {
            System.out.println(letter);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
