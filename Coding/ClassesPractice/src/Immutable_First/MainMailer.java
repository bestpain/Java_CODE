package Immutable_First;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class MainMailer {
    public static void main(String[] args) {
        String[] names = {"Shubham", "Rahul", "Jadeja", "Virat", "Ishant", "Bumrah", "Siraj"};
        List<StringBuilder> population = getNames(names);
        Map<StringBuilder, Integer> counts = new TreeMap<>();
        population.forEach(item -> counts.merge(item, 1, (oldVal, newVal) -> oldVal+ newVal));
        System.out.println(counts);

        StringBuilder rahul = new StringBuilder("Rahul");
        System.out.println("There are "+counts.get(rahul)+ " for " + rahul);

    }

    public static List<StringBuilder> getNames(String[] names) {
        List<StringBuilder> list = new ArrayList<>();
        int index = 3;
        for (String name : names) {
            for (int i = 0; i < index; i++) {
                list.add(new StringBuilder(name));
            }
            index++;
        }
        return list;
    }
}
