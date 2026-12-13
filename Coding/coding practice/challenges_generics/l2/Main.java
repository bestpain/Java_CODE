package challenges_generics.l2;

import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        Pair<String, Integer> p1 = new Pair<>("Rahul" , 99);
        System.out.println(p1.getValue());

        Pair<Integer, String> p2 = p1.swap();
        System.out.println(p2.getValue());

    }
}
