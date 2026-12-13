package DSA;

import java.util.*;

public class GroupAnagrams {

    // Online Java Compiler
// Use this editor to write, compile and run your Java code online

        public static void main(String[] args) {
            String[] inputs = new String[]{"cat", "dog", "act", "god", "tac", "bat"};
            System.out.println(groupAnagramsWithoutSorting(inputs));

        }

    public static List<List<String>> groupAnagramsUsingComputeIfAbsent(String[] input) {
        Map<String, List<String>> groups = new HashMap<>();
        List<List<String>> result = new ArrayList<>();
        for(String s: input) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);
            // 			List<String> anagrams = groups.getOrDefault(sorted, new ArrayList<>());
            groups.computeIfAbsent(sorted, k -> new ArrayList<>())
                    .add(s);
        }
        for(String key: groups.keySet()) {
            result.add(groups.get(key));
        }
        return result;
    }

    public static List<List<String>> groupAnagramsWithoutSorting(String[] input) {
        Map<String, List<String>> groups = new HashMap<>();

        for(String str : input) {

            int[] freq = new int[26];

            for(char c : str.toCharArray()) {
                freq[c - 'a']++;
            }

            StringBuilder key = new StringBuilder();

            for(int count : freq) {
                key.append(count).append("#");
            }

            groups.computeIfAbsent(key.toString(),
                            k -> new ArrayList<>())
                    .add(str);
        }
        return new ArrayList<>(groups.values());
    }

    public static List<List<String>> groupAnagrams(String[] input){
        Map<String, List<String>> anagrams = new HashMap<>();

        for(String s: input){
            char[] word = s.toCharArray();
            Arrays.sort(word);
            String key = String.valueOf(word);
            if(anagrams.containsKey(key)){
                anagrams.get(key).add(s);
            }else{
                anagrams.put(key,
                        new ArrayList(List.of(s)));
            }

        }

        return new ArrayList<>(anagrams.values());

    }
}
