package PatternPrinting.basic;

import java.util.Scanner;

public class simple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no. of Rows: ");
        int r = sc.nextInt();

        System.out.print("Enter the no. of Columns: ");
        int c = sc.nextInt();

        for (int i = 1; i <= r; i++) {        
            for (int j = 1; j <= c; j++) {    
                System.out.print("* ");        
            }
            System.out.println();             
        }

        sc.close();
    }
}
