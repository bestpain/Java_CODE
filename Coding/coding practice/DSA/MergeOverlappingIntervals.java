package DSA;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeOverlappingIntervals {
    public static void main(String[] args) {
        int[][] arr = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        System.out.println(Arrays.deepToString(mergeOverlappingIntervals(arr).toArray()));
    }

    public static List<int[]> mergeOverlappingIntervals(int[][] input) {
        int[][] copied = Arrays.copyOf(input, input.length);
        Arrays.sort(copied , (a,b) -> a[0] - b[0]);
        List<int[]> result = new ArrayList<>();
        result.add(copied[0]);

        for (int i = 1; i < copied.length; i++) {
            int[] lastInterval = result.get(result.size() - 1);

            if (lastInterval[1] >= copied[i][0]) {
                int start = Math.min(lastInterval[0], copied[i][0]);
                int end = Math.max(lastInterval[1], copied[i][1]);

                result.set(result.size() - 1, new int[]{start, end});
            } else {
                result.add(copied[i]);
            }
        }

        return result;
    }

}
