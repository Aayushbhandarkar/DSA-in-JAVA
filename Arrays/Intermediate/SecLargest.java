package Arrays.Intermediate;

import java.util.Scanner;

public class SecLargest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter the number of elements in array: ");
        int n = input.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        if (n < 2) {
            System.out.println("Array me 2 ya zyada elements hone chahiye.");
            return;
        }

        int largest = arr[0];
        int secondLargest = Integer.MIN_VALUE; // smallest possible value

        for (int i = 1; i < n; i++) {
            if (arr[i] > largest) {
                secondLargest = largest; // current largest becomes second largest
                largest = arr[i];        // update largest
            } else if (arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];  // update second largest
            }
        }

        System.out.println("Second Largest Number is: " + secondLargest);
        input.close();
    }
}
