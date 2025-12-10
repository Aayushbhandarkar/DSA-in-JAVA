package Shorting.Bubble;

import java.util.Arrays; // optional if using built-in sort

public class MoveZero {
    public static void main(String[] args) {
        int[] arr = {4, 7, 2, 0, 3, 0, 1, 5};

        int n = arr.length;

        // Step 1: Ascending sort (Bubble Sort)
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // Step 2: Move zeros to the end
        int count = 0; // next non-zero index
        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                arr[count] = arr[i];
                count++;
            }
        }
        while (count < n) {
            arr[count] = 0;
            count++;
        }

        // Print result
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
