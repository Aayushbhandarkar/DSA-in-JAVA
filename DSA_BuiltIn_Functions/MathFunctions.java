// ✅ JAVA DSA IMPORTANT BUILT-IN FUNCTIONS
// ---------------------------------------

public class MathFunctions {
    public static void main(String[] args) {

        // 🧮 1. MATH CLASS FUNCTIONS
        int a = 10, b = 20;
        double x = -25.5;

        System.out.println(Math.max(a, b));   // returns maximum of two numbers
        System.out.println(Math.min(a, b));   // returns minimum of two numbers
        System.out.println(Math.abs(x));      // returns absolute value
        System.out.println(Math.pow(a, 2));   // returns a^b
        System.out.println(Math.sqrt(81));    // returns square root
        System.out.println(Math.cbrt(27));    // returns cube root
        System.out.println(Math.round(5.7));  // rounds to nearest integer
        System.out.println(Math.ceil(4.2));   // rounds up
        System.out.println(Math.floor(4.9));  // rounds down
        System.out.println(Math.random());    // returns random double [0.0, 1.0)

        // Example:
        int num = (int)(Math.random() * 100); // random number 0-99
        System.out.println("Random number: " + num);
    }
}
