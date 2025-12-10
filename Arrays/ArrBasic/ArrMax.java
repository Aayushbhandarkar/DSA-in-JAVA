package Arrays.ArrBasic;

public class ArrMax {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        // assume first element is the max
        int max = arr[0];

        // loop through array to find maximum
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i]; // update max if current element is greater
            }
        }

        System.out.println("Maximum value is: " + max);
    }
}
