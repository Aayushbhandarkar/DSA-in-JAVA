package Arrays.ArrBasic;

import java.util.Scanner;

public class SumArr {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Array size input
        System.out.print("How many numbers of array do you want? ");
        int n = input.nextInt();

        int[] arr = new int[n]; // array banaya

        // 2. Array elements input
        System.out.println("Now enter the numbers:");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        // 3. Sum calculation
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i]; // sum = sum + arr[i]
        }

        // 4. Average calculation
        double avg = (double) sum / n;

        // 5. Result print
        System.out.println("Sum of array is: " + sum);
        System.out.println("Average of array is: " + avg);

        input.close();
    }
}
