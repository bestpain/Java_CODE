package DSA;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(threeSum(new int[]{-2, 0, 1, 1, 2}).toArray()));
    }

    public static List<int[]> threeSum(int[] input) {
        int[] copied = Arrays.copyOf(input, input.length);
        Arrays.sort(copied);

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < copied.length - 2; i++) {

            // Skip duplicate first values
            if (i > 0 && copied[i] == copied[i - 1]) {
                continue;
            }

            int first = copied[i];
            int left = i + 1;
            int right = copied.length - 1;

            while (left < right) {
                int sum = copied[left] + copied[right] + first;
                if (sum == 0) {
                    result.add(new int[]{first, copied[left], copied[right]});

                    // Skip duplicate left values
                    while (left < right && copied[left] == copied[left + 1]) {
                        left++;
                    }

                    // Skip duplicate right values
                    while (left < right && copied[right] == copied[right - 1]) {
                        right--;
                    }

                    right--;
                    left++;
                } else {
                    if (sum < 0) left++;
                    else right--;
                }
            }


        }

        return result;
    }
}
