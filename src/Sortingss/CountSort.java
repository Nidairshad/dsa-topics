package Sortingss;

public class CountSort {

    static void countSort(int arr[]){
        //arr[] orginal array
        //iterate through whole arr
       int largestElement = arr[0] ;
       for(int i = 0 ; i < arr.length ; i ++){
           if(arr[i] > largestElement){
               largestElement = arr[i];
           }
       }
       int newCountArr []= new int [largestElement+1];
       //
        // java automatically aets new arrays to 0
        // for (int i = 0 ; i < newCountArr .length; i++){
          // newCountArr [i] = 0;
      // }
       for (int i = 0 ; i < arr.length ; i ++){
               int current = arr[i];
               newCountArr[current] ++;
           }
       //build sorted arr
        int index = 0 ;
       for (int i = 0 ; i < newCountArr.length ; i ++){
           while (newCountArr[i] > 0){
               arr[index] = i;
               index ++;
               newCountArr[i] --;
           }
       }
        printArr(arr);
       }

        static void printArr(int [] arr){
        for (int i = 0 ; i < arr.length ; i++){
            System.out.print(arr[i] + " ");
        }
    }
    public static void main (String args[]){
        int arr[] = {6,6,5,5,1};
        countSort(arr);
    }
}
