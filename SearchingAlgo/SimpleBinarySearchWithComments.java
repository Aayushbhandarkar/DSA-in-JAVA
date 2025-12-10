public class SimpleBinarySearchWithComments {
    // Function to perform Binary Search
    public static int binarySearch(int[] arr, int target) {
        int left = 0;                // Start index
        int right = arr.length - 1;  // End index

        while (left <= right) {
            int mid = (left + right) / 2;  // Find the middle index

            if (arr[mid] == target) {
                // If middle element is the target, return its index
                return mid;
            } else if (arr[mid] < target) {
                // If target is greater than mid, ignore left half
                left = mid + 1;
            } else {
                // If target is smaller than mid, ignore right half
                right = mid - 1;
            }
        }

        // If we reach here, element was not present
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9};  // Sorted array
        int target = 5;                // Element to search

        int result = binarySearch(arr, target);

        if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found in the array");
        }
    }
}
