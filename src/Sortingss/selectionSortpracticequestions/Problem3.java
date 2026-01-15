package Sortingss.selectionSortpracticequestions;

//Write a function:
//
//boolean isSortedAfterOnePass(int[] arr)
//
//Steps:
//
//Perform only the first pass of selection sort
//
//Check if array is sorted
//
//Return true/false
public class Problem3 {

    public static void main(String args[]){
        int arr[]={5,9,3,1};
        System.out.println(isSortedAfterOnePass(arr));
    }

    static boolean isSortedAfterOnePass(int[] arr){

            int smallest = 0;
            for(int j = 1 ; j <arr.length ; j ++) {
                if (arr[smallest] > arr[j]) {
                    smallest = j;
                }
            }
                //swap
                int temp = arr[0];
                arr[0] = arr[smallest];
                arr[smallest] = temp;


        //check if array is sorted
    for(int i = 0 ; i  < arr.length -1;i++){
        if(arr[i] > arr[i+1]){
            return false;
        }
    }
    return true;
    }
}
