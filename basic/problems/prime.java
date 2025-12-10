package basic.problems;

import java.util.Scanner;

public class prime {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the Number to check if it is Prime or Not:");
        int num = input.nextInt();

        if (num <= 1) {
            System.out.println(num + " is NOT a Prime Number");
        } 
        else if (num == 2) {
            System.out.println(num + " is a Prime Number");
        } 
        else {
            boolean isPrime = true;  
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println(num + " is a Prime Number");
            } else {
                System.out.println(num + " is NOT a Prime Number");
            }
        }
    }
}
