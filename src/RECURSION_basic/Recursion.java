package RECURSION_basic;

public class Recursion {

    public static int fact(int n){
        if(n == 1) return 1;

        return n* fact(n-1);
    }

    public static int sumArr(int arr[],int index){
        if(index == arr.length){
            return 0;
        }
        return arr[index] + sumArr(arr,index+1);
    }

    public static int fibonacci(int n){
        if(n<=1) return n;
        return fibonacci(n-1)+fibonacci(n-2);
    }

    //tasks;
    //print numbers from n to 1 recursively
    public static int printNnums(int n){
        if(n<=1) {
            System.out.println(1 + " ");
            return 0;
        }
        System.out.println(n + " ");
        return printNnums(n-1);
    }

    //print num 0 to n
    public static int printNnumsAsc(int n){
        if (n<0){
           return 0;
        }
        printNnumsAsc(n-1);
        System.out.println(n + " ");
        return n;
    }

    //check if array is sorted
    public static boolean isSorted(int arr[],int ind){
        //base case
        if(ind >= arr.length - 1)
            return true ;//always sorted
        if(arr[ind] > arr [ind+1]){
            return false;
        }
        else return isSorted(arr,ind+1);
    }

    //find first occurence of element
    public static int firstOccurrence(int[] arr, int key, int n) {
        if (n <= 0) return -1; // not found
        if (arr[n - 1] == key) return n - 1;
        return firstOccurrence(arr, key, n - 1);
    }

    public static void main (String args[]){
        int arr[] = {1,2,3};
      // printNnumsAsc(3);
       // System.out.println(isSorted(arr,0));
        System.out.println(firstOccurrence(arr,7,arr.length));
    }
}
