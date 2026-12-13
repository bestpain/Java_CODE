package challenges_stream.basic;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamTerminal {
    public static void main(String[] args) {

        //foreach
        List<String> names = List.of("a", "b", "c");
        names.stream().map(String::toUpperCase).forEach((name) -> System.out.println("Hello " + name));

        // toArray()
        List<String> places = Arrays.asList("x", "y", "z", "ara", "ajmer", "agra", "df");
        Object[] obj = places.stream().filter((name) -> name.startsWith("a")).toArray();
        String[] placesA = places.stream().filter((name) -> name.startsWith("a")).toArray((i) -> new String[i]);
        System.out.println(Arrays.toString(placesA));

        // reduce(BinaryOperator<T> , accumulator)
        List<Integer> values = List.of(1, 2, 4, 7, 9); // sum = 23
        Optional<Integer> sum = values.stream().reduce((a, b) -> a + b);
        System.out.println(sum);

        // collect(Collector<T,A,R> collector)
        List<String> placesRandom = Arrays.asList("x", "y", "z", "ara", "ajmer", "agra", "df");
        List<String> reduced = placesRandom.stream().filter(place -> place.length() > 2).collect(Collectors.toList());
        System.out.println(reduced);

        //count()
        int[] items = new int[]{5, 6, 7, 8, 33};
        System.out.println(Arrays.stream(items).filter(i -> i > 10).count());

        // Min, Max
        Integer[] itemsInt = new Integer[]{5, 6, 7, 8, 33};
        System.out.println(Arrays.stream(itemsInt).max((a, b) -> b - a));
        System.out.println(Arrays.stream(itemsInt).min((a, b) -> b - a));

        // any match  - boolean
        System.out.println(Arrays.stream(itemsInt).anyMatch((a) -> a < 6));

        // all match  - boolean
        // none match - boolean
        // findFirst()
        // findAny() - get random value
        //        placesRandom.parallelStream()


        List<Integer> list = Arrays.stream(new Integer[]{2, 1, 4, 7, 10})
                .filter(val -> val >= 3)
                .sorted()
                .peek(val -> System.out.println("after filter:" + val))
                .map(val -> val * -1)
                .peek(val -> System.out.println("after negating:" + val))
                .sorted()
                .peek(val -> System.out.println("after Sorted:" + val))
                .collect(Collectors.toList());
//        Arrays.sort(List.of(placesRandom).toArray());
//        System.out.println(placesRandom);
        String[] arrPl = placesRandom.toArray(new String[0]);
        Arrays.sort(arrPl);
        System.out.println(Arrays.toString(arrPl));
    }

}
