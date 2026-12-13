package DSA;

import java.util.*;

public class SortStringsBasedOnOccurrence {
    public static void main(String[] args) {
        String[] input = new String[]{"hello","there","not","now","not","what","not","there"};
        System.out.println(Arrays.toString(sortStringsBaseOnOccurrence(input)));
    }

    public static String[] sortStringsBaseOnOccurrence(String[] input) {
        Map<String, Integer> frequency = new HashMap<>();
        for (String s : input) {
            frequency.put(s, frequency.getOrDefault(s, 0) + 1);
        }
        Comparator<String> sortByCount = (a,b) -> {
            int comp = Integer.compare(frequency.get(a) , frequency.get(b));
            if(comp == 0){
                return a.compareTo(b);
            }
            return comp;
        };

        Set<String> sortedStringsSet = new TreeSet<>(sortByCount);

        for(Map.Entry<String, Integer> entry : frequency.entrySet()){
            sortedStringsSet.add(entry.getKey());
        }

        return sortedStringsSet.toArray(new String[]{});
    }
}
