package challenges_stream.basic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamIntermediate {
    public static void main(String[] args) {

        //filter
        Stream<String> nameStream = Stream.of("HELLO", "EVERYBODY", "HOW", "ARE", "YOU", "DOING");
        Stream<String> filteredStream = nameStream.filter(i -> i.length() <= 3);

        List<String> filteredNamedList = filteredStream.collect(Collectors.toList());

        //map
        Stream<String> nameStream1 = Stream.of("HELLO", "EVERYBODY", "HOW", "ARE", "YOU", "DOING");
        Stream<String> filteredStream1 = nameStream1.map(i->i.toLowerCase());
        List<String> filteredNamedList1 = filteredStream1.toList();

        //flatMap
        List<List<String>> sentenceList = Arrays.asList(
                Arrays.asList("I","LOVE","JAVA"),
                Arrays.asList("CONCEPTS","ARE","CLEAR"),
                List.of("ITS","VERY","EASY")
        );

        Stream<List<String>> streamOfNestedList = sentenceList.stream();
        List<String> flattenStrings = streamOfNestedList.flatMap(item-> item.stream()).collect(Collectors.toList());
        System.out.println(flattenStrings);
        Stream<List<String>> streamOfNestedList1 = sentenceList.stream();
        Stream<String> flattenSentenceStream = streamOfNestedList1.flatMap((List<String> name)->
                name.stream().map(i-> i.toLowerCase()));

        List<String> flattenSentenceList =  flattenSentenceStream.collect(Collectors.toList());
        System.out.println(flattenSentenceList);
    }
}
