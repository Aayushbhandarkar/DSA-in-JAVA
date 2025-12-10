package PatternPrinting.mid;

import java.util.Scanner;

public class RevContinuousNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int row = input.nextInt();

        int num = 1;
        for (int i = row; i >= 1; i--) {        // outer loop (rows)
            for (int j = 1; j <= i; j++) {      // inner loop (numbers per row)
                System.out.print(num + " ");    // print number with space
                num++;                          // increment number
            }
            System.out.println();               // next line
        }

        input.close();
    }
}
