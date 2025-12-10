package Arrays.ArrBasic;

import java.util.Scanner;

public class SearchArr {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Array size input
        System.out.print("Enter the number of elements in array: ");
        int n = input.nextInt();

        int[] arr = new int[n];

        // 2. Array elements input
        System.out.println("Now enter the numbers:");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        // 3. Search element input
        System.out.print("Enter the number to search: ");
        int key = input.nextInt();

        boolean found = false;

        // 4. Searching element in array
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                System.out.println(" Number found at index: " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("❌ Number not found in the array.");
        }

        input.close();
    }
}
