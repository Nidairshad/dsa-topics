package Sortingss;

public class ShellSort {


        public static void shellSort(int[] arr) {
            int n = arr.length;

            // Start with a large gap, then reduce it step by step
            for (int gap = n / 2; gap > 0; gap /= 2) {

                // Perform a "gapped" insertion sort for this gap size
                for (int i = gap; i < n; i++) {

                    // Current element to be placed correctly
                    int temp = arr[i];
                    int j = i;

                    // Shift earlier elements that are greater than temp
                    while (j >= gap && arr[j - gap] > temp) {
                        arr[j] = arr[j - gap];
                        j -= gap;
                    }

                    // Place temp in its correct position
                    arr[j] = temp;
                }
            }
        }

        // Utility function to print array
        public static void printArray(int[] arr) {
            for (int num : arr) {
                System.out.print(num + " ");
            }
            System.out.println();
        }

        public static void main(String[] args) {
            int[] arr = {12, 34, 54, 2, 3};

            shellSort(arr);
            printArray(arr);
        }

}
