package DSA;

public class CheckAnagram {
    public static void main(String[] args) {
        System.out.println(checkAnagram("hello", "world"));
    }

    public static boolean checkAnagram(String s1, String s2){
        if(s1.length() != s2.length()) return false;

        int[] seen = new int[26];

        for(char c: s1.toCharArray()){
             ++seen[c - 'a'];
        }

        for(char c: s2.toCharArray()){
             --seen[c - 'a'];
        }

        for(int count: seen){
            if(count != 0) return false;
        }

        return true;
    }
}
