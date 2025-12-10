package basic.problems;


import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the Number to check if it is Even or Odd: ");
        int i = input.nextInt();

        if (i % 2 == 0) {
            System.out.println(i + " is an Even Number");
        } else {
            System.out.println(i + " is an Odd Number");
        }

        input.close(); 
    }
}
