package challenges_multithreading.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        System.out.println("Creating threads");
        Thread t1 = new MyThread();
        t1.start();

        System.out.println("creating runnable thread");
        Runnable runnable = new MyRunnable();
        Thread t2 = new Thread(runnable);
        t2.start();

        Runnable runnableLambda = ()-> System.out.println("thread using lambda expn...");
        Thread t3= new Thread(runnableLambda);
        t3.start();

        Runnable runnableAnonymousClass = new Runnable() {
            @Override
            public void run() {
                System.out.println("thread using runnable anonymous class");
            }
        };

        Thread t4= new Thread(runnableAnonymousClass);
        t4.start();
    }

    ExecutorService executor =
            new ThreadPoolExecutor(
                    2,                          // corePoolSize
                    5,                          // maximumPoolSize
                    60,
                    TimeUnit.SECONDS,
                    new LinkedBlockingQueue<>(100)
            );
}
