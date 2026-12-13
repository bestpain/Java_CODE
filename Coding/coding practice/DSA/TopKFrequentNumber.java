package DSA;

import java.util.*;

public class TopKFrequentNumber {

    public static void main(String[] args) {
        int[] input = new int[]{3, 3, 3, 7, 1, 1, 1, 2, 2, 3};
        System.out.println(Arrays.toString(topKFrequentElements(input, 2)));
    }

    public static int[] topKFrequentElements(int[] nums, int k) {
        //create a hashmap of frequency
        //store the key value inside prieorty heap
        //return the top k

        Map<Integer, Integer> frequency = new HashMap<>();
        for (int i : nums) {
            frequency.put(i, frequency.getOrDefault(i, 0) + 1);
        }

        //create a comparator and declare the prioirty queue which uses the comparator when inserting
        Comparator<Integer> frequencyComparator = new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return frequency.get(o1) - frequency.get(o2);
            }
        };

        PriorityQueue<Integer> frequencyPriorityQueue = new PriorityQueue<>(frequencyComparator);

        // insert into PQ where sorting will be based on frequnecy of each key as decalred inside comparator
        // we are storing the key and sorting isnide PQ based on frequency
        for (int key : frequency.keySet()) {
            frequencyPriorityQueue.offer(key);
            if (frequencyPriorityQueue.size() > k) frequencyPriorityQueue.remove();
        }

        // insert result
        int[] result = new int[k];
        for (int i = k-1; i >= 0; i--) {
            result[i] = frequencyPriorityQueue.remove();
        }

        return result;
    }
}
