package Shorting.Selection;

public class SelectionSortLargest {
    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 7};

        for (int i = 0; i < arr.length - 1; i++) {
            int maxIndex = i; // maan lo current element sabse bada hai

            // baki elements check karo
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > arr[maxIndex]) { // descending => bada check karo
                    maxIndex = j; // agar bada mila to index store karo
                }
            }

            // swap current element aur maxIndex
            int temp = arr[i];
            arr[i] = arr[maxIndex];
            arr[maxIndex] = temp;
        }

        // sorted array print karo
        System.out.print("Sorted array (descending): ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
