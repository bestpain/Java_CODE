package challenges_generics.l1;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4);
        List<String> names = List.of("john" , "cena" ,"randy" , "orton");
        System.out.println(swap(numbers, 1, 3));
        System.out.println(swap(names, 1, 3));

        System.out.println(getMax(numbers));
        System.out.println(getMax(names));
        printArray(List.of(names).toArray());
    }
    //method to swap based on index
    public static <T> List<T> swap(List<T> input, int source ,int destination){
        List<T> output = new ArrayList<>(input);
        T sourceItem = output.get(source);
        output.set(source, output.get(destination));
        output.set(destination, sourceItem);

        return output;
    }

    public static <T extends Comparable<T>> T getMax(List<T> input){
        List<T> output = new ArrayList<>(input);
        T max = output.get(0);
        for(T value: output){
            if(value.compareTo(max) > 0) max = value;
        }

        return max;
    }

    public static <T> void printArray(T[] input){
        for(T val: input){
            System.out.println(val);
        }
    }


}
