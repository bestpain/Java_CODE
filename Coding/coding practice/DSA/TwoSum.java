package DSA;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static void main(String[] args) {
        System.out.println(Arrays.toString(getTwoSumIndex(new int[]{1,3,4,8,4,9}, 12)));
    }

    public static int[] getTwoSumIndex(int[] input,int target){
        if(input.length <= 1 ) return new int[]{};
        Map<Integer, Integer> numIndexMap = new HashMap<>();
        for(int i=0;i<input.length;i++){
            int complement = target - input[i];
            Integer index = numIndexMap.get(complement);
            if(index != null){
                return new int[]{index , i};
            }
            numIndexMap.put(input[i], i);
        }
        return new int[0];
    };
}


