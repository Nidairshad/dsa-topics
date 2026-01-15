package Sortingss.practice_questions;
/* level = medium
You are building a feature that checks if a list is already sorted.
Using Bubble Sort, count how many swaps were made.
If swaps are 0, print: "Already sorted".*/
public class Problem2 {
    public static void main(String args[]){
        int arr[] = {4,5,6};
        int swapcount = 0;
        for(int i = 0 ; i < arr.length -1 ; i++){
            for (int j = 0 ; j < arr.length - i - 1 ; j ++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j+1];
                    arr[j+1] = arr[j];
                    arr[j] = temp;
                    swapcount ++;
                }
            }
        }
        printArr(arr);
        if(swapcount>0){
            System.out.println("swap count :" + swapcount);
        }
        else {
            System.out.println("array already sorted");
        }
    }
    public static void printArr(int arr[]){
        for (int i = 0 ; i  < arr.length  ; i ++){
            System.out.print(arr[i] + "  ");
        }
    }
}


