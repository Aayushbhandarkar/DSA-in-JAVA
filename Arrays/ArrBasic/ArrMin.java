package Arrays.ArrBasic;

import java.util.Scanner;

public class ArrMin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Array size input
        System.out.print("Kitne numbers dalne hain? ");
        int n = sc.nextInt();

        int[] arr = new int[n]; // array banaya

        // 2. Numbers input
        System.out.println("Numbers dalo:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // 3. Minimum nikalna
        int min = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        // 4. Result print
        System.out.println("Smallest number hai: " + min);

        sc.close();
    }
}
