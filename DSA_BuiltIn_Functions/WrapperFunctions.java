// ✅ JAVA DSA IMPORTANT BUILT-IN FUNCTIONS - WRAPPER CLASSES
// ----------------------------------------------------------

public class WrapperFunctions {
    public static void main(String[] args) {

        int num = 100;
        Integer obj = Integer.valueOf(num);       // primitive -> object
        int newNum = obj.intValue();              // object -> primitive

        String strNum = "200";
        int parsed = Integer.parseInt(strNum);    // string -> int
        double dbl = Double.parseDouble("3.14");  // string -> double

        System.out.println(parsed);
        System.out.println(dbl);
    }
}
