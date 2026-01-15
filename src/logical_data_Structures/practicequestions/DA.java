package logical_data_Structures.practicequestions;

/* Dynamic Array Problem #1

Problem:
level :easy
You are given an initially empty dynamic
 array. Perform the following operations:

"add x" → append element x to the end

"remove" → remove the last element (only if array is not empty)

"print" → print the current number of elements in the array

You are given a list of operations.
Implement the dynamic array manually — do NOT use ArrayList
(if using Java)*
also if arrray is filled 1/4 reduce it to half */

public class DA {

     int size;
    int a[] = null;

    DA(int capacity){
        this.size = 0;
         a = new int[capacity];
        for(int i = 0 ; i < a.length;i++){a[i] = -1;}//intilize empty space by-1
    }

    void add(int element){
        if(size == a.length){
            resize(a.length*2);
        }
        a[size]  = element;
        size ++;
        System.out.println("added at index" + size);
    }

    void remove(){
        if (size == 0 ){
            System.out.println("empty array");
            return;
        }
        size--;
        a[size] = 0 ;
        if(size > 0 && size == a.length/4){
            //shrink to half id 1/4
            resize(a.length/2);
        }
    }

    void resize(int newCap){
        int newArr[] = new int [newCap];
        for(int i = 0 ; i < size; i ++){
            newArr[i] = a[i];
        }
        a=newArr;
    }

    void printArr(){
        System.out.println("Array size : " + size);
        for(int i = 0 ; i < a.length ; i ++){
                System.out.println(a[i]);
            }
    }

    public static void main(String args[]){
        DA da = new DA(1);

        da.add(3);
        da.add(4);
        da.add(5);
        da.printArr();
    }
}
