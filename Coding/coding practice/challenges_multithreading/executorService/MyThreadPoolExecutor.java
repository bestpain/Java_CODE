package challenges_multithreading.executorService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class MyThreadPoolExecutor {
    public static void main(String[] args) {

        ExecutorService executor =
                new ThreadPoolExecutor(
                        5,                      // corePoolSize
                        5,                      // maximumPoolSize
                        0L,                     // keepAliveTime
                        TimeUnit.MILLISECONDS,
                        new LinkedBlockingQueue<Runnable>()
                );
    }
}
