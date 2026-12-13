package DSA;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class ValidParentheses {
    public static void main(String[] args) {
        System.out.println(checkValidParentheses("{([}])"));
    }

    public static boolean checkValidParentheses(String input){
        Map<Character, Character> mappings = Map.of(
                ')', '(',
                ']', '[',
                '}', '{'
        );
        Deque<Character> stack = new ArrayDeque<>();
        for(char c: input.toCharArray()){
            if(c == '(' || c == '[' || c == '{' ){
                stack.push(c);
            }else{
                if(stack.isEmpty()) return false;
                if(stack.peek() == mappings.get(c)){
                    stack.pop();
                }else{
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static boolean validParentheses(String input) {

        if (input == null || input.isEmpty()) {
            return true;
        }

        Map<Character, Character> map = Map.of(
                '(', ')',
                '{', '}',
                '[', ']'
        );

        Deque<Character> stack = new ArrayDeque<>();

        for (char c : input.toCharArray()) {

            if (map.containsKey(c)) {

                stack.push(c);

            } else if (map.containsValue(c)) {

                if (stack.isEmpty()) {
                    return false;
                }

                char open = stack.pop();

                if (map.get(open) != c) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}
