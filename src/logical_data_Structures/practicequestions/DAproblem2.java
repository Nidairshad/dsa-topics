package logical_data_Structures.practicequestions;

/* problem 2: easy
Implement a dynamic array (no ArrayList) that supports the following operations:

add x → append at end

insert i x → insert value x at index i

remove → remove last element

print → print all current elements (only actual size elements, not full capacity)

Rules

If inserting at an index greater than size, print:

Invalid index


When array is full, double size.

When array falls to 1/4 filled, shrink to half.

Shifting is required:

e.g., if array = [2, 5, 7, 9] and you run
insert 1 100
result must be:
[2, 100, 5, 7, 9]*/

public class DAproblem2 {
    int size;
    int a[] = null;

    DAproblem2(int capacity){
        size = 0;
        a= new int[capacity];
        for (int i = 0 ; i < a.length ; i ++){
            a[i] = -1;
        }
    }

    void add(int element){
        if(size==a.length){
            resize(a.length*2);
        }
        a[size] = element;
        size++;
        System.out.println("item added");
    }

    void insertAtIndex(int element , int index){
        if(index>size){
            System.out.println("invalid index");
            return;
        }
       if(size==a.length){
           resize(a.length*2);
       }
       //shift elemnts to right
        for(int i = size ; i >index ; i --){
            a[i] = a[i--];
        }
        a[index] = element;
        size++;
    }

    void remove(int element){
        if(size == 0 ){
            return;
        }
        size--;

        if(size>0 && size == a.length/4){
            //shrink
            resize(a.length/2);
        }
    }

    void resize(int newCap){
        int newArr[] = new int[newCap];
        //copy only used element
        for(int i = 0 ;i<size ; i ++){
            newArr[i] = a[i];
        }
        a=newArr;
    }

    void printArr(){
        for (int i = 0 ; i < size ; i ++){
            System.out.print(a[i]+ " ");
            System.out.println();
        }
    }

    public static void main (String args[]){
        DAproblem2 da = new DAproblem2(2);
        da.add(3);
        da.printArr();
    }
}
