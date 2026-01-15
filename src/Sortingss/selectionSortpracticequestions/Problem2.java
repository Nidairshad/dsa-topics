package Sortingss.selectionSortpracticequestions;
/* Find the k-th smallest element using Selection Sort idea

Don't fully sort—just run selection until the k-th element is placed.

Input: array = [7, 4, 6, 3, 9, 1], k = 3
Output: 4*/
public class Problem2 {

    public static void main(String args[]){
        int arr[] = { 3,45,2};
        System.out.println(findKthSmallestEleSelectionSort(arr,2));
    }
    static int findKthSmallestEleSelectionSort(int arr[], int k) {

        for (int i = 0; i < k; i++) {

            int smallest = i;

            // find smallest in the remaining array
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[smallest]) {
                    smallest = j;
                }
            }

            // now swap OUTSIDE the inner loop
            int temp = arr[i];
            arr[i] = arr[smallest];
            arr[smallest] = temp;
        }

        return arr[k - 1];  // return after k passes
    }

}
