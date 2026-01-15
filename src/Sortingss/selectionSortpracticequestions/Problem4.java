package Sortingss.selectionSortpracticequestions;

//Sort only the even-indexed positions of the array using Selection Sort.
//Leave odd-indexed positions unchanged.
//
//Indexes start from 0:
//
//even indexes → 0, 2, 4, 6, ...
//
//odd indexes → 1, 3, 5, ...
public class Problem4 {

    public static void main (String args[]){
        int arr[] = {2,3,1,0,-1};
        sortAtEvenIndexes(arr);
    }
    static void sortAtEvenIndexes(int arr[]){
        for (int i = 0 ; i < arr.length - 1 ; i+=2){
            int smallest = i;
            for (int j = i + 1 ; j<arr.length ; j+=2){
                if(arr[smallest] > arr[j]){
                    smallest = j;
                }
            }
            //swap
            int temp = arr[i];
            arr[i] = arr[smallest];
            arr[smallest] = temp;
        }
        printArr(arr);
    }

    static void printArr(int arr[]){
        for(int i = 0 ;  i < arr.length  ; i ++){
            System.out.println(arr[i]);
        }
    }
}
