package interview.altimetrik;

//Design a Java collection that stores unique strings in sorted order automatically.
//Rules:
//Duplicate values should be ignored.
//All strings should be sorted alphabetically.
//The string "Other" should always appear at the end, regardless of alphabetical order.
//All other strings should follow normal alphabetical sorting.

import java.util.*;

//input - {"KLU", "SLU", "HCU", "KLU", "JNTU", "Other"}
//output - {"HCU", "JNTU", "KLU", "SLU", "Other"}
public class main {
    public static void main(String[] args) {
        List<String> input = List.of("KLU", "SLU", "HCU", "KLU", "JNTU", "Other");
        Set<String> sorted = new TreeSet<>();

        for(String s: input){
            if(!(s == "Other")) sorted.add(s);
        }

        List<String> result = new ArrayList<>(sorted);
        result.add("Other");
        System.out.println(result);

        // sort the strings
        // for each add to hashset , ignore for "Other"

        // return back a list


    }
}

// 2 services
// cache
// eh cache
// DB calls - indexing, query optimisation, Dto projections, avoid n+1,
// bean scope - singelton , prototype- new bean , request - create new bean, session - bean
// client -> api gatweay , attacks, ips: { "" , "55"} -> service discovery -> user service ->
// service down ->
// scaling microservice ->
// micrometer, prmoethnous



