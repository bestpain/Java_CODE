package challenges_collections.linkedlist;

import java.util.LinkedList;

public class ReverseLinkedL {
    public static <T> LinkedList<T> reverseLinkedList(LinkedList<T> list){
        for(T value: list){
            System.out.println(value);
        }
        return new LinkedList<T>();
    }
}
