package challenges_collections.map;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Test {
    public static void main(String[] args) {
        System.out.println(frequencyCounter(List.of("apple", "banana", "apple", "orange", "banana", "apple")));
    }

    public static Map<String, Integer> frequencyCounter(List<String> words) {
        Map<String, Integer> counter = new LinkedHashMap<>();
        for (String s : words) {
           counter.put(s, counter.getOrDefault(s, 0) + 1);
        }
        return counter;
    }
}
