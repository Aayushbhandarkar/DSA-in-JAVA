package PatternPrinting.mid;

import java.util.Scanner;

public class ContinuousNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int row = input.nextInt();

        int num = 1; // starting number

        for (int i = 1; i <= row; i++) {      // outer loop for rows
            for (int j = 1; j <= i; j++) {    // inner loop for numbers
                System.out.print(num + " ");  // print current number
                num++;                        // increment number
            }
            System.out.println();             // move to next line
        }

        input.close();
    }
}
