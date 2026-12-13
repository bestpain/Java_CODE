package challenges_stream;

import java.util.*;
import java.util.stream.Collectors;

public class SecondLargestUniqueNumber {
    public static void main(String[] args) {
        List<Integer> integers = List.of(16, 74, 83, 77, 98, 13, 5, 77);
        System.out.println(getSecondLargest(integers));
    }

    public static Integer getSecondLargest(List<Integer> integerList) {
        return integerList.stream().distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("No second largest element"));
    }
}
