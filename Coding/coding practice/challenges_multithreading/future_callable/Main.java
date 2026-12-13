package challenges_multithreading.future_callable;

import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        System.out.println("should run before");

        Callable<Integer> c = () -> {
            System.out.println("from callable" + Thread.currentThread().getName());
            Thread.sleep(4444);
            return 100;
        };

        Future<Integer> integerFuture = executorService.submit(c);

        executorService.execute(()-> System.out.println("fdf" + " "  +  Thread.currentThread().getName()));

        try {
            System.out.println(integerFuture.get() + " "  + Thread.currentThread().getName());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        executorService.shutdown();
    }
}
