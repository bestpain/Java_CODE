package DSA;

import java.util.HashMap;
import java.util.Map;

// prefix sum using runningsum
public class LongestSubarrayWithSumK {
    public static void main(String[] args) {
        int[] nums = new int[]{1, -1, 5, -2, 3};
        System.out.println(longestSubarrayWithSumK(nums, 3));
    }

    public static int longestSubarrayWithSumK(int[] input, int target) {
        int maxLength = 0;
        int runningSum = 0;
        Map<Integer, Integer> seen = new HashMap<>();
        seen.put(0, -1);

        for(int i = 0;i< input.length;i++){
            runningSum += input[i];

            if(seen.containsKey(runningSum-target)) maxLength = Math.max(maxLength ,
                    i - seen.get(runningSum-target));

            seen.put(runningSum , seen.getOrDefault(runningSum , i));
        }

        return maxLength;
    }
}
