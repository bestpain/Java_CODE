package challenges_collections.linkedlist;

import java.util.LinkedList;

public class LinkedListChallenges {

    public static void main(String[] args) {
        LinkedList<Integer> values = new LinkedList<>();
        values.add(5);
        values.add(10);
        values.add(15);

        ReverseLinkedL.reverseLinkedList(values);
    }
}
