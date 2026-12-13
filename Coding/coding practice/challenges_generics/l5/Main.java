package challenges_generics.l5;

import java.util.List;
import java.util.function.BinaryOperator;

public class Main {
    public static void main(String[] args) {
        System.out.println(sum(List.of(1,2,3)));
    }

    public static double sum(List<? extends Number> input) {
        double result = 0;

        for(Number val: input){
            result += val.doubleValue();
        }

        return result;
    }

//    public static <T> T add(BinaryOperator<? extends Number> adder, T a, T b) {
//        return adder.apply(a, b);
//    }
}
