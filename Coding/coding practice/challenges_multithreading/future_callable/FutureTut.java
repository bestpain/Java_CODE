package challenges_multithreading.future_callable;

import java.util.concurrent.*;

public class FutureTut {

    public static void main(String[] args) {
        ExecutorService executorService = new ThreadPoolExecutor(
                2,                      // corePoolSize
                5,                      // maximumPoolSize
                0L,                     // keepAliveTime
                TimeUnit.MILLISECONDS,
                new LinkedBlockingQueue<Runnable>()
        );

        Callable<Integer> callable = () -> {
            Thread.sleep(5000);
            return 555;
        };

        Future<?> integerFuture = executorService.submit(callable);
        System.out.println(integerFuture.isDone());
        try {
            System.out.println(integerFuture.get(2, TimeUnit.SECONDS));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        } catch (TimeoutException e) {
            throw new RuntimeException(e);
        }finally {
            executorService.shutdown();
        }
    }
}
