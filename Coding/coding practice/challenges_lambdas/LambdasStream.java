package challenges_lambdas;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);
}

public class LambdasStream {
    public static void main(String[] args) {

        System.out.println("Threads and Runnable");
        Runnable r = new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello from thread 1");
            }
        };
        r.run();
        Thread t1 = new Thread(() -> System.out.println("Hello"));
        t1.start();
        Runnable r1 = () -> System.out.println("testing");
        Runnable r2 = () -> System.out.println("testing");
        r1.run();

        System.out.println("Streams and collection");
        List<Integer> list = Arrays.asList(5, 2, 8, 1, 3);
        System.out.println("before sort::" + " " + list);
        list.sort((a, b) -> a - b);
        list.sort((a, b) -> b - a);
        System.out.println("after sort::" + " " + list);

        list.forEach((a) -> {
            if (a % 2 == 0) System.out.println(a);
        });

        List<String> names = Arrays.asList("Nikhil", "Aman", "Raj", "Ankit");

        List<String> aNames =
                names.stream().filter(name -> name.charAt(0) == 'A')
                        .map(name -> name.toUpperCase()).toList();
        aNames.forEach(System.out::println);


        System.out.println("Custom functional interface and lambdas");
        MathOperation add = new MathOperation() {
            @Override
            public int operate(int a, int b) {
                return a + b;
            }
        };

        int res = add.operate(5, 6);
        System.out.println(res);

        MathOperation addLambda = (a, b) -> a + b;
        int lambdaAddRes = addLambda.operate(6, 6);
        System.out.println(lambdaAddRes);

        MathOperation muntiplyLambda = (a, b) -> a * b;
        int lambdaMulRes = muntiplyLambda.operate(7, 7);
        System.out.println(lambdaMulRes);


    }

}
