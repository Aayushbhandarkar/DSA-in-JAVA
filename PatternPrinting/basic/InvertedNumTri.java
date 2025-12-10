package PatternPrinting.basic;

import java.util.Scanner;

public class InvertedNumTri {

    public static void main(String[] args) {
        Scanner row = new Scanner(System.in);
        System.out.print("Enter the No. of Rows : ");
        int r = row.nextInt();
        

        for(int i = r ; i>=1 ; i--){
            for(int j = 1 ; j<=i ; j++){
                System.out.print(j);
            }

            System.out.println();
        }
    }
}