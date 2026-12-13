package challenges_collections.list;

import java.util.*;

public class Test {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(new Integer[]{4, 5, 6, 4, 2, 5, 6, 7, 2}));
        removeDuplicates(list);
        System.out.print(list);
        System.out.println("----------------");
        System.out.println(longestIncreasingConsecutiveSubsequence(Arrays.asList(new Integer[]{10, 20, 30, 10, 40, 50, 60, 5, 6})));
        System.out.println(longestIncreasingConsecutiveSubsequence(Arrays.asList(new Integer[]{5, 1, 2, 3, 4, 0, 7, 8})));

    }

    //Write a Java program to remove all duplicate elements from the list while preserving the original order of the remaining elements.
    public static <T> void removeDuplicates(List<T> myList) {
        Iterator<T> it = myList.iterator();
        Set<T> seen = new HashSet<>();
        while (it.hasNext()) {
            T value = it.next();
            if (seen.contains(value)) it.remove();
            else seen.add(value);
        }
    }

    //Write a Java method that returns the longest increasing consecutive subsequence from the list.
    public static List<Integer> longestIncreasingConsecutiveSubsequence(List<Integer> myList) {
        if (myList.isEmpty()) return List.of();
        if (myList.size() == 1) return List.of(myList.get(0));

        int l = 0;
        int startIndex = 0, endIndex = 1;
        int currentLength = 1, maxLength = 1;
        for (int r = 1; r < myList.size(); r++) {
            if (myList.get(r) > myList.get(r - 1)) {
                currentLength++;
            } else {
                if (currentLength > maxLength) {
                    maxLength = currentLength;
                    startIndex = l;
                    endIndex = r;
                }
                currentLength = 1;
                l = r;
            }
        }
        return myList.subList(startIndex, endIndex);
    }
}
