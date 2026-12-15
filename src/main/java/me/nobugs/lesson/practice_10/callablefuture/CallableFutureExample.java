package me.nobugs.lesson.practice_10.callablefuture;

import java.util.Random;
import java.util.concurrent.*;

public class CallableFutureExample {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newSingleThreadExecutor();

        Callable<Integer> dnaResult = () -> {
            System.out.println("Сложноное вычисление DNA");
            Thread.sleep(10000);
            int randomDnaResult = new Random().nextInt();
            return  randomDnaResult;
        };

        Future<Integer> future = executorService.submit(dnaResult);

        System.out.println("Результат DNA: " + future.get());

        executorService.shutdown();


    }

}
