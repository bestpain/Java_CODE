package challenges_multithreading.executorService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

public class Main {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(3); // internally it calls new ThreadPoolExecutor()

        executorService.execute(() -> {
                    System.out.println("Task running from executorService execute method call");
                    System.out.println(Thread.currentThread().getName());
                }
        );

        executorService.submit(() -> {
            System.out.println("Task running from executorService submit method call");
            System.out.println(Thread.currentThread().getName());
        });

        for (int i = 1; i <= 10; i++) {

            int task = i;

            executorService.submit(() -> {
                System.out.println(
                        "Task " + task +
                                " executed by " +
                                Thread.currentThread().getName());
            });
        }
        executorService.shutdown();
    }
}
