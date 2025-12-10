package Shorting.Bubble;

public class BubbleShort {

    public static void main(String[] args) {

        int[] arr = {4, 7, 2, 9, 3, 1, 0, 5};

        // Simple bubble sort (ascending order)
        
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // print sorted array
        System.out.println("Sorted array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
