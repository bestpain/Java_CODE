package Concurrrency.One;

import java.util.concurrent.TimeUnit;

public class Test {
    public static void main(String[] args) {
        Thread currentThread = Thread.currentThread();
        System.out.println(currentThread.getClass().getName());

        System.out.println(currentThread);
        printThreadState(currentThread);

        currentThread.setName("Nitish baba");
        currentThread.setPriority(Thread.MAX_PRIORITY);
        printThreadState(currentThread);

        Thread customThread = new CustomThread();
        customThread.start();
        
        Runnable runnable = ()->{
            for(int i=0;i<8;i++){
                System.out.print(" 2 ");
                try{
                    TimeUnit.MILLISECONDS.sleep(250);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        };

        Thread newThread = new Thread(runnable);
        newThread.start();

        for (int i = 0; i < 3; i++) {
            System.out.print(" 0 ");
            try{
                TimeUnit.SECONDS.sleep(1);
            }catch (InterruptedException e){
                e.printStackTrace();
            }

        }
    }

    public static void printThreadState(Thread thread) {

        System.out.println("----------------------");
        System.out.println("Thread ID: " + thread.getId());
        System.out.println("Thread Name: " + thread.getName());
        System.out.println("Thread Priority: " + thread.getPriority());
        System.out.println("Thread State: " + thread.getState());
        System.out.println("Thread Group: " + thread.getThreadGroup());
        System.out.println("Thread Is Alive: " + thread.isAlive());
        System.out.println("----------------------");
    }
}

