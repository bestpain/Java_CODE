package DSA;

import java.util.*;

public class StringsToIntegerStreams {
    public static void main(String[] args) {
        List<String> input = List.of(
                "12",
                "apple",
                "-5",
                "cat",
                "99",
                "dog"
        );

        List<Integer> integers = input.stream().map(i -> convertStringToInteger(i)).filter(i -> Objects.nonNull(i)).toList();
        System.out.println(integers);

    }

    public static Integer convertStringToInteger(String s) {
        try {
            return Integer.parseInt(s);
        } catch (RuntimeException e) {
        }
        return null;
    }
}
