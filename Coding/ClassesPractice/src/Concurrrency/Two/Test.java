package Concurrrency.Two;

public class Test {
    public static void main(String[] args) {

        System.out.println("Main thread running");
        try {
            Thread.sleep(1000);
            System.out.println("Main thread paused for one second");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Thread thread = new Thread(() -> {
            String tname = Thread.currentThread().getName();
            System.out.println(tname + " should take 10 dots to run.");
            for (int i = 0; i < 10; i++) {
                System.out.print(". ");
                try {
                    Thread.sleep(5000);
                    System.out.println("A. State = " + Thread.currentThread().getState() + " " + Thread.currentThread().getName());
                } catch (InterruptedException e) {
                    System.out.println("\nWhoops!! " + tname + " interrupted.");
                    System.out.println("A1. State = " + Thread.currentThread().getState() + " " + Thread.currentThread().getName());
//                    Thread.currentThread().interrupt();
                    return;
                }
            }
            System.out.println("\n" + tname + " completed.");
        });

        System.out.println(thread.getName() + " starting");
        thread.start();

        //suppose downloading a file in a thread and need to stop after 2 second since taking more time
        long now = System.currentTimeMillis();
        while (thread.isAlive()) {
            System.out.println("\n waiting for thread to complete.");
            try {
                Thread.sleep(2000);
                System.out.println("B. State = " + thread.getState() + " " + Thread.currentThread().getName());

                if (System.currentTimeMillis() - now > 2000) {
                    thread.interrupt();
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println("C. State = " + thread.getState());
//        try {
//            Thread.sleep(2000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//        thread.interrupt();


    }

}
