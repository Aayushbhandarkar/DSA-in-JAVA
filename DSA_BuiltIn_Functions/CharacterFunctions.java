// ✅ JAVA DSA IMPORTANT BUILT-IN FUNCTIONS - CHARACTER
// ---------------------------------------------------

public class CharacterFunctions {
    public static void main(String[] args) {

        char c = 'A';
        char d = '5';
        char e = ' ';

        System.out.println(Character.isLetter(c));    // checks if letter
        System.out.println(Character.isDigit(d));     // checks if digit
        System.out.println(Character.isWhitespace(e));// checks if space
        System.out.println(Character.toLowerCase(c)); // converts to lowercase
        System.out.println(Character.toUpperCase('b'));// converts to uppercase
    }
}
