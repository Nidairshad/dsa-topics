package Sortingss.insertionsortpq;

/* level : very easy
* Sort the following array using insertion sort:
[5, 2, 4, 6, 1, 3]
Write the array after each pass.*/
public class Problem2 {

   static void insertionSort(int arr[]){
        for (int i= 1; i <arr.length  ; i++){
            int current = arr[i];
            int j = i-1;
            while(j >=0 && current < arr[j]){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = current;
            System.out.println("after" + i + "pass array is:");
            printArray(arr);
            System.out.println();
        }
    }

     static void printArray(int [] arr){
        for (int i = 0 ; i < arr.length ; i ++){
            System.out.print(arr[i] + ", ");
        }
    }
    public static void main(String args[]){
        int arr[] = {5,4,3,2,1};
        insertionSort(arr);
    }
}
