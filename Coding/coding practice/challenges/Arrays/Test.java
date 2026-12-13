package challenges.Arrays;

import java.util.*;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Test {
    public static void main(String[] args) {
        int[] rotateArrayResult = rotateArray(new int[]{1, 2, 3, 4, 5, 6, 7}, 3);
        Collection<Integer> removeDuplicatesResult = removeDuplicates(new ArrayList<>(List.of(1, 2, 4, 6, 4, 9, 1)));
        removeDuplicatesInPlace(new ArrayList<>(List.of(1, 2, 4, 6, 4, 9, 1)));
        System.out.println(removeVowelUsingIterator(new ArrayList<>(List.of("a", "b", "c", "d", "e", "i", "p", "o"))));
        System.out.println("--------------");
        System.out.println(reverseLinkedList(new Integer[]{4, 6, 4, 34, 56, 30, 33, 57}));
        System.out.println(thirdLargestElement(new int[]{4, 6, 4, 34, 56, 30, 33, 57}));
        System.out.println(maximumProductTriplet(new int[]{10, 3, 5, 6, 20}));
        System.out.println(maximumProductTriplet(new int[]{-10, -3, -5, -6, -20}));
        System.out.println(maximumProductTriplet(new int[]{1, -4, 3, -6, 7, 0}));

    }

    public static int[] rotateArray(int[] arr, int k) {
        if (k == 0 || k > arr.length) return arr;
        int[] before = Arrays.copyOfRange(arr, 0, k + 1);
        int[] after = Arrays.copyOfRange(arr, k + 1, arr.length);
        int[] result = new int[arr.length];
        System.arraycopy(arr, arr.length - k, result, 0, arr.length - (k + 1));
        System.arraycopy(arr, 0, result, k, arr.length - (k));
        System.out.println(Arrays.toString(result));
        return IntStream.concat(Arrays.stream(after), Arrays.stream(before)).toArray();
    }

    public static ArrayList<Integer> removeDuplicates(List<Integer> myList) {
//        Collection<Integer> result = new LinkedHashSet<>();
//        for (Integer item : myList) {
//            result.add(item);
//        }
//        return new LinkedHashSet<>(myList);
        return new ArrayList<>(new LinkedHashSet<>(myList));
    }

    public static void removeDuplicatesInPlace(List<Integer> list) {
        Set<Integer> seen = new HashSet<>();
        Iterator<Integer> iterator = list.iterator();

        while (iterator.hasNext()) {
            int val = iterator.next();
            if (seen.contains(val)) {
                iterator.remove();
            } else seen.add(val);
        }
        System.out.println(list);
    }

    public static List<String> removeVowelUsingIterator(List<String> values) {
//        Iterator<String> it = values.iterator();
        for (Iterator<String> iter = values.iterator(); iter.hasNext(); ) {
            String s = iter.next().toLowerCase();
//            if(s.startsWith("a") || s.startsWith("e") || s.startsWith("i") || s.startsWith("o") || s.startsWith("u")){
//                iter.remove();
//            }
            if ("aieou".indexOf(s.charAt(0)) >= 0) {
                iter.remove();
            }
        }
        return values;
    }

    public static List<Integer> reverseLinkedList(Integer[] values) {
        List<Integer> linkedList = new LinkedList<>(List.of(values));
        List<Integer> result = new LinkedList<>();
        ListIterator<Integer> it = linkedList.listIterator(linkedList.size());
        while (it.hasPrevious()) {
            result.add(it.previous());
        }
        return result;
    }

    public static List<Integer> reverseLinkedListOptimized(Integer[] values) {
        List<Integer> linkedList = new LinkedList<>(List.of(values));
        Collections.reverse(linkedList); // built-in
        return linkedList;
    }

    public static int thirdLargestElement(int[] arr) {
        int n = arr.length;
        int largest = Integer.MIN_VALUE;
        for (int i = 1; i < n; i++) {
            if (arr[i] > largest) largest = arr[i];
        }
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 1; i < n; i++) {
            if (arr[i] < largest && arr[i] > secondLargest) secondLargest = arr[i];
        }
        int thirdLargest = Integer.MIN_VALUE;
        for (int i = 1; i < n; i++) {
            if (arr[i] < secondLargest && arr[i] > thirdLargest) thirdLargest = arr[i];
        }
        return thirdLargest;
    }

    public static int  maximumProductTriplet(int[] arr) {
        int n = arr.length;
        int[] copy = arr.clone();
        Arrays.sort(copy);
//        if(copy[])
        int productsOfThree = copy[0]*copy[1]*copy[2];

        return productsOfThree;
    }
}

