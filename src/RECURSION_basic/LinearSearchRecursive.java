package RECURSION_basic;

public class LinearSearchRecursive {
    public static int lsRec(int arr[] ,int index, int item){
        if(index==arr.length){
            return -1; //not found
        }
        if(arr[index] == item){
            return index;
        }

        return lsRec(arr,index+1,item);
    }

    public static void main(String args[]){
        int arr[] = {1,2,3,4,5};
        System.out.println(lsRec(arr,0,3));//found
        System.out.println(lsRec(arr,0,8));//not found
    }
}
