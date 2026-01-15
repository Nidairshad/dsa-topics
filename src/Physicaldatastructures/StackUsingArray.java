package Physicaldatastructures;

public class StackUsingArray {

    //array requires size
    int top = -1 ;
    int size;
    int []stackArray ;

    StackUsingArray(int size){
     this.size=size;
     this.stackArray = new int[size];
        for(int i = 0 ; i < size ; i++ )
            stackArray[i] = - 1; //initilize
    };

    void push(int data){
        if(top == size -1 ){
            resize();
        }
        top++;
        stackArray[top] = data;

    }
    boolean isEmpty(){
        return top==-1;
    }

    int pop(){
        if(isEmpty())return -1;
        int popVal = stackArray[top];
        top--;

        return popVal;
    }

    int peek(){
        if (isEmpty())return -1 ;
        return stackArray[top];
    }

    void resize(){
        if(top==size -1 ){
            size = size*2;
        }
        int[] newArr = new int[size];
        for(int i = 0 ; i  <=top ; i ++){
            newArr[i] = stackArray[i];
        }
        stackArray = newArr;
    }

    void printStackArr(){
        if (isEmpty()){return ;}
        for(int i = top ; i >= 0 ; i --){
            System.out.println(stackArray[i]);
        }
    }

    public static void main(String args[]){
        StackUsingArray sa = new StackUsingArray(1);

        sa.push(1);
        System.out.println(sa.isEmpty());
        sa.push(2);
        sa.printStackArr();
        System.out.println("   -----------");

        System.out.println("deleted " + sa.pop());
        System.out.println("current value at top "   + sa.peek());
        sa.printStackArr();
        System.out.println("size of array : "  +  sa.size);

    }
}
