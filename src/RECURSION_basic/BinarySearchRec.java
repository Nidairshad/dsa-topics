package RECURSION_basic;

public class BinarySearchRec {
    public static int bsRec(int arr[], int hi , int lo , int key){
        if(lo > hi){
            return -1;//base case
        }
        int mid = (lo + hi)/2;

        if (arr[mid] == key){
            return key;
        }
        if (arr[mid] >key){
            return bsRec(arr,mid-1,lo,key);
        }
        //if arr[mid] is larger then search on left half
        return bsRec(arr,hi,mid+1,key);
    }
    public static void main(String args[]){
        int arr [] = {2,3,4};
        System.out.println(bsRec(arr,arr.length-1,0,4));

    }
}
