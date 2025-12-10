// ✅ JAVA DSA IMPORTANT BUILT-IN FUNCTIONS - STRING
// ------------------------------------------------

public class StringFunctions {
    public static void main(String[] args) {

        String str = "Hello Java";

        System.out.println(str.length());            // returns length
        System.out.println(str.charAt(1));           // returns char at index
        System.out.println(str.toUpperCase());       // converts to uppercase
        System.out.println(str.toLowerCase());       // converts to lowercase
        System.out.println(str.indexOf('a'));        // returns first index of character
        System.out.println(str.lastIndexOf('a'));    // returns last index
        System.out.println(str.contains("Java"));    // checks if contains substring
        System.out.println(str.startsWith("He"));    // checks prefix
        System.out.println(str.endsWith("va"));      // checks suffix
        System.out.println(str.equals("Hello Java"));// compares content
        System.out.println(str.replace("Java", "World")); // replaces substring
        System.out.println(str.substring(6));        // substring from index
        System.out.println(str.substring(0, 5));     // substring between range
        System.out.println(str.trim());              // removes leading/trailing spaces
        System.out.println(str.concat(" Rocks!"));   // joins strings
    }
}
