package challenges_methodreference;


import java.util.ArrayList;
import java.util.List;
import java.util.function.*;

class Calculator {
    static Integer add(Integer a, Integer b) {
        return a + b;
    }
}

public class Basic {
    public static void main(String[] args) {
        Calculate c1 = new Calculate<Integer>(){
            @Override
            public Integer operate(Integer a, Integer b) {
                return a+b;
            }
        };

        Calculate<Integer> c2 = (a,b) -> a+b;
        int ab = c2.operate(1,1);

        // method reference
        Calculate<Integer> c3 = MathUtil::sum;
        int cd = c3.operate(5,9);
        System.out.println(cd);

        Function<String, Integer> length = String::length;
        System.out.println(length.apply("yooo"));
        Function<String, String> f = String::toUpperCase;
        System.out.println(f.apply("check"));

        Consumer<String> c = System.out::println;
        c.accept("kyuuu");

        Supplier<List<String>> s = ArrayList::new;
        List<String> methodRefList = s.get();
        methodRefList.add("dekho");
        System.out.println(methodRefList);

        Predicate<String> p = String::isEmpty;
        System.out.println(p.test(""));

        //Level 2
        BiFunction<Integer, Integer, Integer> max = Math::max;
        System.out.println(max.apply(4,9));

        BiFunction<Integer, Integer, Integer> add = Integer::sum;
        System.out.println(add.apply(4,4));

        Calculator calc = new Calculator();

        Calculate<Integer> cc = Calculator::add;

    }

    public static class MathUtil{
        public static int sum(int a, int b){
            return a+b;
        }
    }
}
