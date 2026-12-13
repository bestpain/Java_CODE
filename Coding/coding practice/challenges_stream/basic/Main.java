package challenges_stream.basic;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("a", 10);
        map.put("b", 20);
        map.put("c", 30);
        map.put("d", 40);

        Set<String> keys = map.keySet();
        System.out.println(keys);
        Collection<Integer> values = map.values();
        System.out.println(values);
        Stream<String> streamKeys = map.keySet().stream();
        Set<String> keysSet = streamKeys.map(i -> i + " yoo").collect(Collectors.toSet());
        System.out.println(keysSet);

        //flatmap
        System.out.println("---------------- flatmap");
        Map<Integer, Map<String, String>> names = new HashMap<>();
        Map<String, String> p1 = new HashMap<>();
        Map<String, String> p2 = new HashMap<>();
        Map<String, String> p3 = new HashMap<>();
        Map<String, String> p4 = new HashMap<>();
        p1.put("virat", "kohli");
        p2.put("jinder", "mahal");
        p3.put("randy", "orton");
        p4.put("john", "cena");

        names.put(1, p1);
        names.put(2, p2);
        names.put(3, p3);
        names.put(4, p4);

        System.out.println(names);

        List<String> words = List.of("John", "Cena", "Randy");

        List<List<Character>> mapped = words.stream().map(word -> word.chars().mapToObj(c -> (char) c).collect(Collectors.toList())).toList();

        System.out.println(mapped);

        // Using flatMap → produces Stream<Character>
        List<Character> flatMapped = words.stream().flatMap(word -> word.chars().mapToObj(c -> (char) c)).collect(Collectors.toList());
        System.out.println(flatMapped); // [H, e, l, l, o, W, o, r, l, d]


        System.out.println("------------ grouping by");

        List<String> wordss = List.of("apple", "banana", "apricot", "berry", "cat");

        // Grouping words by their first letter
        Map<Character, List<String>> groupedByFirstLetter = wordss.stream().collect(Collectors.groupingBy(s -> s.charAt(0)));

        System.out.println(groupedByFirstLetter);
        // Output: {a=[apple, apricot], b=[banana, berry], c=[cat]}

        List<String> fruits = Arrays.asList("apple", "banana", "pear", "kiwi", "apricot");

        Map<Integer, List<String>> grouped = fruits.stream()
                .collect(Collectors.groupingBy(String::length));

        System.out.println(grouped);

        Map<Integer, Long> nameCount = fruits.stream()
                .collect(Collectors.groupingBy(String::length, Collectors.counting()));

        System.out.println(nameCount);

    }


}
