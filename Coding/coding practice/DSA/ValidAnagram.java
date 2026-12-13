package DSA;

import java.util.HashMap;
import java.util.Map;

public class ValidAnagram {


    public static void main(String[] args) {
        System.out.println(validAnagram("listen","silent"));
    }
    
    public static boolean validAnagram(String s1, String s2) {
        if(s1.length() != s2.length()) return false;
        // store frequency of s1
        Map<Character, Integer> frequency = new HashMap<>();
        for(int i=0; i<s1.length(); i++) {
            char current = s1.charAt(i);
            frequency.put(current, frequency.getOrDefault(current, 0)+ 1);
        }

        for(int i=0; i<s2.length(); i++) {
            char current = s2.charAt(i);
            if(!frequency.containsKey(current)) return false;
            frequency.put(
                    current,
                    frequency.get(current) - 1
            );
            if(frequency.get(current) < 0) return false;
        }

        return true;
    }

}
