package Week4;

import java.util.ArrayList;

public class Combiner {

    public static void main(String[] args) {
        ArrayList<Integer> list1 = new ArrayList<Integer>();
        ArrayList<Integer> list2 = new ArrayList<Integer>();

        list1.add(4);
        list1.add(3);

        list2.add(5);
        list2.add(10);
        list2.add(7);

        // Call the method to combine list2 into list1
        combine(list1, list2);

        System.out.println(list1); // Expected: [4, 3, 5, 10, 7]
        System.out.println(list2); // Expected: [5, 10, 7]
    }

    /**
     * Inserts all items from the 'second' list into the 'first' list.
     */
    public static void combine(ArrayList<Integer> first, ArrayList<Integer> second) {
        // Exercise 41.1: Using the addAll method
        first.addAll(second);
    }
}