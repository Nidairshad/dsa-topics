package Sortingss.insertionsortpq;
/*level = medium
* do insertion sort to sort array of strings (names)*/
public class Problem1 {
    public static void main(String args[]){
        String arr[] = {"zainab","yahya","mukesh","george"};

      insertionSortAlphabetically(arr);
    }

    static void insertionSortAlphabetically(String arr[]){
        for(int i = 1 ; i < arr.length  ; i ++){
            String current = arr[i];
            int j = i - 1;
            while(j>=0 && arr[j].compareTo(current)>0){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = current;
        }
        printArray(arr);
    }
    public static void printArray(String arr[]) {
        for (int i = 0; i < arr.length ; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
