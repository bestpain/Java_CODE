package challenges_stream.basic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamCreate {

    public static void main(String[] args) {

        // from collections
        List<Integer> list = new ArrayList<>(Arrays.asList(1,5,9));
        Stream<Integer> streamFromIntegerList = list.stream();

        //from array
        Integer[] intArr = {5,1,9,66,33};
        Stream<Integer> streamFromArray = Arrays.stream(intArr);

        //from static method
        Stream<Integer> streamFromStatic = Stream.of(1,5,9);

        //from stream builder
        Stream.Builder<Integer> streamFromStreamBuilder = Stream.builder();
        streamFromStreamBuilder.add(1000).add(5111);

        // from stream Iterate
        Stream<Integer> streamFromIterate = Stream.iterate(1,i->i+10).limit(5);

    }
}
