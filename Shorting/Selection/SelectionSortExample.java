package Shorting.Selection;

public class SelectionSortExample {
    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 7};

        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i; // maan lo current element sabse chhota hai

            // baki elements check karo
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j; // agar chhota mila to uska index store karo
                }
            }

            // swap karo (current position aur minIndex ke element)
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }

        // sorted array print karo
        System.out.print("Sorted array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
