package challenges_concurrency.q2;

import java.util.concurrent.atomic.AtomicReference;

public class PrintEvenAndOdd {
    private static final Object lock = new Object();
    private static int commonValue = 1;

    public static void main(String[] args) {
        Runnable odd = () -> {
            synchronized (lock) {
                while (commonValue <= 100) {

                    while (commonValue % 2 == 0) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }

                    if (commonValue > 100) {
                        lock.notifyAll();
                        break;
                    }

                    System.out.println(Thread.currentThread().getName()
                            + " : " + commonValue);

                    commonValue++;

                    lock.notifyAll();
                }
            }
        };

        Runnable even = () -> {
            synchronized (lock) {
                while (commonValue <= 100) {

                    while (commonValue % 2 != 0) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }

                    if (commonValue > 100) {
                        lock.notifyAll();
                        break;
                    }

                    System.out.println(Thread.currentThread().getName()
                            + " : " + commonValue);

                    commonValue++;

                    lock.notifyAll();
                }
            }
        };

        Thread oddThread = new Thread(odd, "Odd");
        Thread evenThread = new Thread(even, "Even");

        oddThread.start();
        evenThread.start();
    }
}
