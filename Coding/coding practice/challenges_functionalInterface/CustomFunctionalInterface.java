package challenges_functionalInterface;

import java.util.Map;
import java.util.function.Function;

public class CustomFunctionalInterface {
    public static void main(String[] args) {
        Operate<Integer> add = new Operate<Integer>() {
            @Override
            public Integer operate(Integer a, Integer b) {
                return a+b;
            }
        };

        System.out.println(add.operate(4,5));

        Operate<Integer> sum = ((a,b) -> a-b);
        System.out.println(execute(10,20, sum));

        Function<Integer, Integer> f = (a) -> a*2;
        System.out.println(operate(f, 11));
    }

    public static <T> T execute(T a, T b , Operate<T> operation){
        return operation.operate(a, b);
    }

    public static Integer operate(Function<Integer, Integer> op,Integer arg){
        return op.apply(arg);
    }

}
