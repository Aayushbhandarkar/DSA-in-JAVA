package Arrays.Intermediate;

public class ReverseArr {
    public static void main(String[] args) {
        int[] arr = {10, 20, 50, 40, 30};

        System.out.println("Original Array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        int i = 0;
        int n = arr.length - 1; // 👈 last index

        while (i < n) {
            int temp = arr[i];
            arr[i] = arr[n];
            arr[n] = temp;
            i++;
            n--;
        }

        System.out.println("\n\nReversed Array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
