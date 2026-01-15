package Sortingss.countSortproblems;

/*
Given an array nums, return an
array where each element is replaced with
 how many numbers in the array are smaller than it.
Example:
Input: [8,1,2,2,3] → Output: [4,0,1,1,3]
 */
public class CountSmallNum {

    public static void printArr(int []arr){
        for (int i = 0 ; i < arr.length ; i ++){
            System.out.println(arr[i]);
        }
    }
 //O(N^2)->brute force
    public static void countSmall(int[]arr){
        int countArr[] = new int[arr.length];

        for (int i = 0 ; i < arr.length;i++){
            for (int j = 0 ; j< arr.length ; j ++){
                if (arr[i] > arr[j]){
                    countArr[i]++;
                }
            }
        }
        printArr(countArr);
    }

    //optimized o(n+k)
    static void optimizedCountSmallersthanCurrent(int arr[]){
    int max =0;
    //step 1: find max
        for (int i = 0 ; i < arr.length;i++) {
        if (max < arr[i]) max = arr[i];
    }
        //step 2 : frequency arr
    int freqArr[] = new int[max + 1];
            for (int i = 0 ; i< arr.length ; i++) {
                freqArr[arr[i]]++;
                }

 //step 3 :prefix sum
for (int i = 1; i < freqArr.length ; i ++){
    freqArr[i] = freqArr[i] + freqArr[i-1];
}
        //step 4:build result
        int result[] = new int[arr.length];
for (int i = 0 ; i  < arr.length ; i ++){
    if (arr[i] == 0 ){
        result[i] = 0 ;}
    else {
        result[i]  = freqArr[arr[i] - 1];
    }
}
    printArr(result);
    }

    public static void main(String args[]){
        int arr[] = {8,1,2,2,3};
        //countSmall(arr);
        optimizedCountSmallersthanCurrent(arr);
    }
}
