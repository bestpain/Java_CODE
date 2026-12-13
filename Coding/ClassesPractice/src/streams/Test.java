package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test {
    public static void main(String[] args) {
        List<String> s = new ArrayList<>();
        s.add("a");
        s.add("z");
        s.add("b");

        Stream<List<String>> myStream = Stream.of(s);
        myStream.forEach(i -> System.out.println(i));

        String[] arr = {"l", "m", "v" };
        Stream<String> str = Arrays.stream(arr);
        str.forEach(i -> System.out.println(i));

        Stream<Integer> vals = Stream.of(3, 55, 443, 23);
        vals.forEach(System.out::println);

        List<String> names = Arrays.asList("cena", "punk", "randy");
        long count = names.stream().filter(i -> i.length() > 4).count();
        List<String> result = names.stream().filter(name -> name.startsWith("p"))
                .map(String::toUpperCase).collect(Collectors.toUnmodifiableList());
        System.out.println(count);
        System.out.println(result);

    }
}
