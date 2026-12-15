package me.nobugs.lesson.homeWork9.task3;

public class Main {
    public static volatile boolean stop = false;

    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            long counter = 0;
            while (!stop) {
                counter++;
            }
            System.out.println("Поток остановлен, счетчик дошел до " + counter);
        });

        worker.start();
        Thread.sleep(2000);
        stop = true;
        worker.join();
    }
}
