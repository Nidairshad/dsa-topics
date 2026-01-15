package Sortingss;

public class QuickSort {
    public static void quickSort(int arr[],int start,int end){
        if(start < end) {
            int pIndex = partition(arr, start, end);
            quickSort(arr, start, pIndex - 1);
            quickSort(arr, pIndex + 1, end);
        }
    }

    public static int partition(int arr[], int start, int end) {
        int pivot = arr[end];
        int pIndex = start;
        for (int i = start; i < end; i++) {
            if (arr[i] <= pivot) {
                //shift
                swap(arr, i, pIndex);
                pIndex = pIndex + 1; //move to next place after that
            }
        }
        //place pivot at correct position
        swap(arr, pIndex, end);
        return pIndex;

    }

    public static void swap(int arr[],int i , int j){
        int temp =arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void printArr(int arr[]){
        for(int i = 0 ; i < arr.length ; i ++){
            System.out.print(arr[i] + " ");
        }
    }
    public static void main(String args[]){
        int arr[]={7,6,2,90,10};
        System.out.println("before sorting");
        printArr(arr);
        System.out.println("\nafter sorting");
        quickSort(arr,0,arr.length-1);
        printArr(arr);
    }
}
