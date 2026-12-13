package DSA;

//Sliding Window Sum (Last K Elements)
//For each index i, calculate the sum of the current element and the previous k - 1 elements.
//If there are fewer than k elements before index i, sum all elements from index 0 to i.
//Input: array = [1, 2, 3, 4, 5] //k = 3
//Output:[1, 3, 6, 9, 12]
//Explanation:
//Index 0: 1
//Index 1: 1 + 2 = 3
//Index 2: 1 + 2 + 3 = 6
//Index 3: 2 + 3 + 4 = 9
//Index 4: 3 + 4 + 5 = 12
//Result: [1, 3, 6, 9, 12]

import java.util.Arrays;

public class SumOfSizeKWindow {
    public static void main(String[] args) {
        int[] input = new int[]{1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(sumOfWindowSizeK(input, 3)));
    }

    public static int[] sumOfWindowSizeK(int[] input, int k) {
        int n = input.length;
        int sum = 0;
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
           sum+= input[i];

           if(i >= k) {
               sum -= input[i-k];
           }
           result[i] = sum;
        }
        return result;
    }
}
