package interview;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

//true,true,true,true,true,false
//true,true,true,false,true,true,true
//true,true,false
//true,true,true,true,true,true,false,true,
//true,true,true,false
//true,true,true,true,true,true,true,false
//false
//true,true,true,false


public class Baxter {
    public static void main(String[] args) {
        boolean[] input = {true, true, true, true, true, false,
                true, true, true, false, true, true, true,
                true, true, false, true, true, true, true, true, true, false
        };

        int maxSuccessBuild = 0;
        Map<Integer, Integer> transformed = transformBuild(input);
        // if odd  then calualte max
        // hold tempsum with previous and current

        System.out.println(transformed);
        int prev = 0;
        int count = 0;

        for (Map.Entry<Integer, Integer> entry : transformed.entrySet()) {
            int key = entry.getKey();
            int value = entry.getValue();
            count = count + value;
            count = count - prev; // 3
            prev = count - value; // 5
            maxSuccessBuild = Math.max(maxSuccessBuild, count); //8
        }
        System.out.println(maxSuccessBuild);
    }

    public static Map<Integer, Integer> transformBuild(boolean[] arr) {
        Map<Integer, Integer> buildCounts = new LinkedHashMap<>();
        List<Boolean[]> output = new ArrayList();


        //true,true,true,true,true,false
        //true,true,true,false,true,true,true
        //true,true,false
        int currentLine = 0;
        int count = 0;
        for (boolean status : arr) {
            if (status) {
                count++;
            } else {
                buildCounts.put(currentLine, count);
                currentLine++;
                count = 0;
            }
        }
        return buildCounts;
    }

}
