package challenges_multithreading.threads;

public class MyRunnable implements Runnable{
    @Override
    public void run() {
        System.out.println("Running from runnable thread...");
    }
}
