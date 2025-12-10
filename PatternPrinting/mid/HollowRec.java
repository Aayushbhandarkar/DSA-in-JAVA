package PatternPrinting.mid;

import java.util.Scanner;

public class HollowRec {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        for (int i = 1; i <= rows; i++) {         // outer loop → rows
            for (int j = 1; j <= cols; j++) {     // inner loop → columns
                if (i == 1 || i == rows || j == 1 || j == cols) {
                    System.out.print("*");        // border stars
                } else {
                    System.out.print(" ");        // spaces inside
                }
            }
            System.out.println();                 // new line after each row
        }

        sc.close();
    }
}
