package DSA;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

// prefix sum
public class SubArraySumEqualsK {
    public static void main(String[] args) {
        int[] nums = new int[]{2, -1};
        System.out.println(subArraySumEqualsK(nums, 1));
    }

    public static int subArraySumEqualsK(int[] input, int target) {
        // create prefix
        int count = 0;
        int[] prefixSum = new int[input.length];
        Map<Integer, Integer> seen = new HashMap<>();
        prefixSum[0] = input[0];
        seen.put(0, 1);

        for (int i = 1; i < prefixSum.length; i++) {
            prefixSum[i] = prefixSum[i - 1] + input[i];
        }

        // iterate prefix and store into hashmap and increment count when match
        for (int i = 0; i < prefixSum.length; i++) {
            if (seen.containsKey(prefixSum[i] - target)) count = count + seen.get(prefixSum[i] - target);
            seen.put(prefixSum[i], seen.getOrDefault(prefixSum[i], 0) + 1);
        }
        return count;
    }
}
