package basic.problems;

import java.util.Scanner;

public class AreaOfCir {
    public static void main(String[] args) {
        double pi = 3.14;
       double r = getRadius();
       System.out.println("Your Area of the circle is " + (pi*r*r));
        

    }

      public static double getRadius() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please Enter the Radius: ");
        double radius = scanner.nextDouble();
        scanner.close();
        return radius;
    }
    
}
