import java.util.*;

public class SortCounting {

    public static void CountingSort(int[] arr) {
        int largest = Integer.MIN_VALUE;

        // Step 1: Find the largest element
        for (int i = 0; i < arr.length; i++) {
            largest = Math.max(largest, arr[i]);
        }

        // Step 2: Create count array
        int count[] = new int[largest + 1];
        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;
        }

        // Step 3: Sort - put values back in the original array
        int j = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {  //  fixed condition
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
    }

    // Optional: Add printArr method to show result
    public static void printArr(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = {1, 4, 1, 3, 2, 4, 3, 7};
        CountingSort(arr);
        printArr(arr);  //  add this to see output
    }
}
