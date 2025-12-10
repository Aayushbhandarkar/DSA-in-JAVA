// ✅ JAVA DSA IMPORTANT BUILT-IN FUNCTIONS - ARRAYS
// ------------------------------------------------

import java.util.Arrays;

public class ArraysFunctions {
    public static void main(String[] args) {

        int[] arr = {5, 3, 9, 1, 7};

        Arrays.sort(arr);                        // sorts array in ascending order
        System.out.println(Arrays.toString(arr)); // prints array as string

        int index = Arrays.binarySearch(arr, 7); // binary search (array must be sorted)
        System.out.println("Index of 7: " + index);

        int[] newArr = Arrays.copyOf(arr, 3);    // copies first 3 elements
        System.out.println(Arrays.toString(newArr));

        int[] filledArr = new int[5];
        Arrays.fill(filledArr, 10);              // fills all elements with 10
        System.out.println(Arrays.toString(filledArr));

        System.out.println(Arrays.equals(arr, newArr)); // compares two arrays
    }
}
