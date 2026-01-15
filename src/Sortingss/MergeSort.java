package Sortingss;

public class MergeSort {

    public static void divide(int arr[] ,int si , int ei){
        int mid = si + (ei - si) / 2 ;

        if (si >=ei){
            return; //only single element left or array is emptied
        }
        divide(arr,si,mid); //left arr
        divide(arr,mid+1,ei); //right sub arr

        conquer(arr,si,mid,ei);
    }

    public static void conquer(int arr[] ,int si,int mid,int ei){
        int merged[] = new int[ei - si + 1];

        int ind1 = si; //tracks 1st arr
        int ind2 = mid + 1; //tracks the 2nd arr starting

        int x = 0 ; //tracks merged arr index
        while(ind1 <= mid && ind2 <= ei){
            if (arr[ind1] <= arr[ind2]){
                //if lesser put in merged arr
                merged[x++] = arr[ind1++];
            }
            else {
                //else right arr[indx2] would be smaller
                merged[x++] =arr[ind2++];
            }
        }
        //print the remaining elements of right and left sub
        // array by comarping wih mid for left sub arr ei
        //for right sub arr ei
        // as it is as theyre already sorted
        while (ind1<=mid){
            merged[x++] = arr[ind1++];
        }

        while (ind2<=ei){
            merged[x++] = arr[ind2++];
        }
        //merge after that
        for (int i = 0, j = si ; i<merged.length ; i++,j++){
            arr[j] = merged[i];
        }
    }
    public static void main(String args[]){
        int arr[] = {6,3,9,5,2,8};
        int n = arr.length;

        divide(arr,0,n-1);
        //print
        for (int i = 0 ;  i<n;i++){
            System.out.println(arr[i] + " ");
        }
        System.out.println();
    }
}