package Lambda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Supplier;

public class Second {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList("Alpha", "Beta", "Bravo", "Gamma", "Delta"));
        for (String s : list) {
            System.out.println(s);
        }
        System.out.println("-------");
        list.forEach(s -> System.out.println(s));

        Operation<Number> numbersOperator = new Operation<Number>() {
            @Override
            public Number operate(Number value1, Number value2) {
                return null;
            }
        };
        List<Number> numbers = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        int result = calculator((a, b) -> a * b, 5, 10);
        String result2 = calculator((a, b) -> a.toUpperCase() + " " + b.toUpperCase(), "Rahul", "Gandu");

        var coords = Arrays.asList(new Double[]{34.3442, -98.8585}, new Double[]{32.3442, -77.8585}, new Double[]{11.3442, -54.8585});

        // using consumer functional interfaces
        coords.forEach((s) -> System.out.println(Arrays.toString(s)));

        //passing method as lambda expn and calling one lambda fn from another
        BiConsumer<Double, Double> p1 = ((lat, lng) -> System.out.printf("[lat:%.3f lon:%3f]%n", lat, lng));
        processPoint(coords.get(0)[0], coords.get(0)[1], p1);
        System.out.println("------");
        coords.forEach(s -> processPoint(s[0], s[1], p1));

        //using predictive Functional interfaces
        System.out.println(list);
        list.removeIf((s) -> s.equalsIgnoreCase("Bravo"));
        System.out.println(list);

        // using function functional interface - it returns something
        list.replaceAll(s -> s.charAt(0) + "-" + s.toUpperCase());
        System.out.println(list);

        String[] emptyStrings = new String[10];
        System.out.println(Arrays.toString(emptyStrings));
        Arrays.fill(emptyStrings, "");
        System.out.println(Arrays.toString(emptyStrings));
        Arrays.setAll(emptyStrings, (i) -> "" + (i + 1) + ". ");
        System.out.println(Arrays.toString(emptyStrings));

        //using Supplier Functional interface does not accept any input arguments but produces a result of a specified type
        String[] names = new String[]{"John","Cena","Punk","Cody","Rock","Seth"};
        String[] randomList = randomlySelectedValue(20,names,()->new Random().nextInt(0,names.length));
        System.out.println(Arrays.toString(randomList));
    }

    //using custom interface
//    public static <T> T calculator(Operation<T> function, T value1, T value2) {
//        T result = function.operate(value1, value2);
//        System.out.println("Result of operation : " + result);
//        return result;
//    }

    //using custom interface on my method
    public static <T> Integer calculator(Operation<Integer> function, Integer value1, Integer value2) {
        Integer result = function.operate(value1, value2);
        System.out.println("Result of operation : " + result);
        return result;
    }

    //using Java BinaryOperator interface
    public static <T> String calculator(BinaryOperator<String> function, String value1, String value2) {
        String result = function.apply(value1, value2);
        System.out.println("Result of operation : " + result);
        return result;
    }

    public static <T> void processPoint(T t1, T t2, BiConsumer<T, T> consumer) {
        consumer.accept(t1, t2);
    }

    //Supplier Functional interface does not accept any input arguments but produces a result of a specified type
    public static String[] randomlySelectedValue(int count, String[] values, Supplier<Integer> s) {
        String[] randomStrings = new String[count];
        for (int i = 0; i < count; i++) {
            randomStrings[i] = values[s.get()];
        }
        return randomStrings;
    }
}
