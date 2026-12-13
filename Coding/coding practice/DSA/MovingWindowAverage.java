package DSA;

import java.util.Arrays;

public class MovingWindowAverage {
    public static void main(String[] args) {
        System.out.println("Hello World");
        int[] arr = {1, 3, 2, 6, -1, 4, 1, 8, 2};
        System.out.println(Arrays.toString(movingWindowAverage(arr, 5)));
        System.out.println(Arrays.toString(movingWindowAveragePrefixSum(arr, 5)));
    }

    public static double[] movingWindowAverage(int[] arr, int size) {

        double[] result= new double[arr.length-size + 1]; // 5

        int sum = 0;

        for(int i=0; i<size; i++) sum+= arr[i];


        for(int i=size; i<=arr.length; i++) {
            result[i- size] = (double) sum/size;
            if(i == arr.length) break;
            sum += arr[i];
            sum -= arr[i-size];
        }

        return result;
    }

    public static double[] movingWindowAveragePrefixSum(int[] arr, int size) {

        double[] result= new double[arr.length-size + 1]; // 5

        int[] prefixSum = new int[arr.length + 1];

        for(int i=0; i<arr.length; i++) prefixSum[i+1] = prefixSum[i] + arr[i];


        for(int i=size; i<=arr.length; i++) {
            int sum = prefixSum[i] - prefixSum[i - size];
            result[i - size] = (double) sum / size;
        }

        return result;
    }
}
