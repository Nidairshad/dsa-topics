package Sortingss.insertionsortpq;

//Sort only the odd-indexed elements, leave even-indexed unchanged:
//        [8, 3, 7, 1, 6, 2]
//
//Odd indexes → 1,3,5 → Sort elements at indexes 1,3,5: (3,1,2)
public class Problem3 {

    static void insertionSortOddIndexes(int arr[]){
        for (int i= 1; i <arr.length  ; i=i+2){
            int current = arr[i];
            int j = i-2;
            while(j >=0 && current < arr[j]){
                arr[j+2] = arr[j];
                j-=2;
            }
            arr[j+2] = current;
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
        insertionSortOddIndexes(arr);
    }
}


