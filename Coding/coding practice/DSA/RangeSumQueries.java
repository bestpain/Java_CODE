package DSA;

import java.util.Arrays;

// Prefix Sum
public class RangeSumQueries {
    public static void main(String[] args) {
        int[] nums = {2, 4, 1, 7, 3, 6};

        int[][] queries = {
                {1, 3},
                {0, 2},
                {2, 5}
        };

        System.out.println(Arrays.toString(rangeSumQueries(nums, queries)));
    }

    public static int[] rangeSumQueries(int[] nums, int[][] queries) {
        int[] prefixSum = new int[nums.length];
        prefixSum[0] = nums[0];

        int[] result = new int[queries.length];

        for (int i = 1; i < nums.length; i++) {
            prefixSum[i] = prefixSum[i-1] + nums[i];
        }

        for (int i = 0; i < queries.length; i++) {
            int rightPrefixSum = prefixSum[queries[i][1]];
            if (queries[i][0] == 0) {
                result[i] = rightPrefixSum;
            } else {
                result[i] = rightPrefixSum - prefixSum[queries[i][0] - 1];
            }
        }

        return result;
    }
}
