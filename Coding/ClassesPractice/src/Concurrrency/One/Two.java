package Concurrrency.One;

public class Two {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        t.start();

        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
        }
        System.out.println(t.getState()); // TIMED_WAITING
    }

}
