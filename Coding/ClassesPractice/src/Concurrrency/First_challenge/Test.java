package Concurrrency.First_challenge;

import java.util.concurrent.TimeUnit;

public class Test {
    public static void main(String[] args) {
        Runnable runnable = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    Thread.sleep(1000);
                    if (i % 2 != 0) System.out.println(Thread.currentThread().getName() + " " + i);
                } catch (InterruptedException e) {
                    System.out.println(Thread.currentThread().getName() + " was interrupted.");
                    Thread.currentThread().interrupt();
                    return;
//                    throw new RuntimeException(e);
                }
            }
        });
        Thread t1 = new MyThread();
        Thread t2 = new Thread(runnable);

        t1.start();
        t2.start();

        t2.interrupt();

//        long now= System.currentTimeMillis();
//        while(t2.isAlive()){
//            try {
//                Thread.sleep(1000);
//                if(System.currentTimeMillis() - now >2500){
//                    t2.interrupt();
//                }
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        }

    }


}
