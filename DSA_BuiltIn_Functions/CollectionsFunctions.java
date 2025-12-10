// ✅ JAVA DSA IMPORTANT BUILT-IN FUNCTIONS - COLLECTIONS
// -----------------------------------------------------

import java.util.*;

public class CollectionsFunctions {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(5, 2, 8, 1, 9));

        Collections.sort(list);                      // ascending order
        System.out.println(list);

        Collections.reverse(list);                   // reverse list
        System.out.println(list);

        Collections.shuffle(list);                   // random shuffle
        System.out.println(list);

        System.out.println(Collections.max(list));    // maximum element
        System.out.println(Collections.min(list));    // minimum element
        System.out.println(Collections.frequency(list, 2)); // count occurrences
    }
}
