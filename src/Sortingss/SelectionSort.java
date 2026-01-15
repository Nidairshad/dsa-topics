package Sortingss;

public class SelectionSort {
    public static void main(String args[]){


       int arr[] = {7,6,5,4,3};

       for(int i = 0 ; i < arr.length - 1 ; i ++){
           int smallest = i;
           for(int j = i + 1 ; j < arr.length ; j++){
               if(arr[smallest]>arr[j]){
                   j = smallest;
               }
               int temp = arr[smallest];
               arr[smallest] = arr[j];
               arr[j] = temp;
           }
       }

        printArray(arr);
    }
    public static void printArray(int[]arr){
        for(int i = 0 ; i  < arr.length -1 ; i ++) {
            System.out.print(arr[i] + " ");
        }
    }
}
