package DSA;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Stack;

public class DailyTemperatures {

    public static void main(String[] args) {
        int[] temperatures = {73, 74, 75, 71, 69, 72, 76, 73};
        System.out.println(Arrays.toString(getDailyTemperaturesOptimized(temperatures)));
    }

    public static int[] getDailyTemperatures(int[] temperatures){
        int[] result = new int[temperatures.length];

        for(int i = 0;i<temperatures.length;i++){
            int max = 0;
            for(int j=i+1;j<temperatures.length;j++){
                max++;
                if(temperatures[j]> temperatures[i]){
                    result[i] = max;
                    break;
                }
            }
        }
        return result;
    }

    public static int[] getDailyTemperaturesOptimized(int[] temperatures){
        if (temperatures == null || temperatures.length == 0) return new int[0];
        int[] result = new int[temperatures.length];

        //iterate though each, store the index in stack if value greator and pop the previous element in stack
        // in result store the diff of stack ind - i
        //incase of small just store the index in stack
        Deque<Integer> stack= new ArrayDeque<>();
        for(int i=0;i<temperatures.length;i++){
            // incase next number is bigger
                while(!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]){
                    int prevstack = stack.pop();
                    result[prevstack] = i- prevstack;
                }
                stack.push(i);
        }
        return result;
    }

}
