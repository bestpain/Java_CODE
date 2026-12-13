package challenges_generics.l4;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        List<String> names = List.of("john", "jinder", "randy", "punk");
        Predicate<String> minLength = (name) -> name.length() > 4;
        Function<String, String> toUpperCase = (name) -> name.toUpperCase();
        Function<String, Integer> length = (name) -> name.length();
        System.out.println(filter(names, minLength));
        System.out.println(map(names, length));
    }

    public static <T> List<T> filter(List<T> input, Predicate<T> testFn) {
        List<T> result = new ArrayList<>();
        for (T value : input) {
            if (testFn.test(value)) result.add(value);
        }
        return result;
    }

    public static <T, R> List<R> map(List<T> input, Function<T, R> mapping){
        List<R> result = new ArrayList<>();
        for(T value: input){
            result.add(mapping.apply(value));
        }
        return result;
    }
}
