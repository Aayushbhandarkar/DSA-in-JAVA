package Arrays.ArrBasic;

import java.util.Scanner;

public class EvenSum {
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

        // 3. Sum of even numbers
        int sum = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 == 0) { // check element, not n
                sum += arr[i];
            }
        }

        // 4. Result print
        System.out.println("The sum of even numbers in the array is: " + sum);

        input.close();
    }
}
