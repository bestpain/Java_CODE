package challenges_strings;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        String str = "abcdabceabcfabch";
//        System.out.println(subStringCounter(str, "abc"));
//        System.out.println(countCharacters("banana", 'a'));
//        System.out.println(firstOccurrence("abracadabra", "cad"));
//        System.out.println(firstOccurrence("hello", "world"));
//        System.out.println(countOverlapping("ababa", "aba"));
//        System.out.println(longestPalindrome("babad"));
        System.out.println(revereString("hello"));

    }

    public static int subStringCounter(String input, String subString) {
        int result = 0;
        int m = input.length();
        int n = subString.length();
        for (int i = 0; i < m - n; i++) {
            int j = 0;
            //run while loop if values are equal and keep
            while (j < n && input.charAt(j + i) == subString.charAt(j)) {
                j++;
            }
            if (j == n) {
                result++;
            }
        }
        return result;
    }

    public static int countCharacters(String s, char c) {
        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c) result++;
        }
        return result;
    }

    public static int firstOccurrence(String s, String target) {
        int m = s.length();
        int n = target.length();

        for (int i = 0; i<=m-n;i++){
            int j=0;
            while(j<n && s.charAt(j+i) == target.charAt(j)){
                j++;
            }
            if(j == n) return i;
        }
        return -1;
    }

    public static int countOverlapping(String s, String subString) {
        int result = 0;
        int m = s.length();
        int n = subString.length();
        for (int i = 0; i <= m - n; i++) {
            int j = 0;
            while (j < n && s.charAt(j + i) == subString.charAt(j)) {
                j++;
            }
            if (j == n) {
                result++;
            }
        }
        return result;
    }

    public static String longestPalindrome(String s) {
       int l = 0;
       int r = s.length();
       //if equal then another loop else decremenet
       for(int i=l;i<s.length()/2;i++){
           if(s.charAt(i) == s.charAt(r)){
               int a = l;
               int b = r;
               while(s.charAt(a) == s.charAt(b) && l<s.length()/2){
                   a++;
                   b--;
               }
           }
       }
       return "";
    }

    public static String revereString(String s){
        char[] reversed = new char[s.length()];
//        StringBuilder sb = new StringBuilder(s);
//        return sb.reverse().toString();
        // [5,5] [5,4] [5,3] [5,2] [5,1]
        for(int i= 0 ;i < s.length();i++){
            reversed[i] = s.charAt(s.length() - i - 1);
        }
        return new String(reversed);
//        return Arrays.toString(reversed);
    }
}

//babad
