package interview;

//Input: a[] = [2, 4, 7, 10], b[] = [2, 3]
//Combined sorted array = [2, 2, 3, 4, 7, 10]

import java.util.Arrays;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        //create a new ararray by concating a and b
        //return  sorted
        Integer[] a = new Integer[]{2, 4, 7, 10};
        Integer[] b = new Integer[]{2, 3};

        System.out.println(Arrays.toString(mergeArraySorted(a, b)));

    }

    public static Integer[] mergeArraySorted(Integer[] a, Integer[] b) {
        int totalLength = a.length + b.length;
        Integer[] result = new Integer[totalLength];
//        //n
//        for (int i = 0; i < a.length; i++) {
//            result[i] = a[i];
//        }
//        for (int j = 0; j < b.length; j++) {
//            result[a.length + j] = b[j];
//        }
//
//        System.out.println(Arrays.toString(result));
//        //nlogn
//        Arrays.sort(result);
        //n+nlogn
        //nlogn
//Input: a[] = [2, 4, 7, 10], b[] = [2, 3]

        int i=0;
        int j=0;
        int maxLength = Math.min(a.length,b.length);
        int currentPointer= 0;
        for(int k=0; k<maxLength ;i++){
            if(a[i] == b[i]) {
                result[currentPointer++] = a[i++];
                result[currentPointer++] = b[j++];
//                i++;
//                j++;
                System.out.println(currentPointer + " "+ " "+ j +" "+i);
            }else if(a[i] < b[j]){
                result[currentPointer++] = a[i++];
            }else if(a[i] > b[j]){
                result[currentPointer++] = b[j];
                if(j<=maxLength) j++;
            }
            System.out.println(Arrays.toString(result));
        }
        return result;
    }
}
