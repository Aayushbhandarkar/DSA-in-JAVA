package basic.problems;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number to reverse: ");
        int num = input.nextInt();

        int reversed = 0;

        while (num != 0) {
            int digit = num % 10; // get last digit
            reversed = reversed * 10 + digit; // build reversed number
            num = num / 10; // remove last digit
        }

        System.out.println("Reversed Number is: " + reversed);

        input.close();
    }
}
