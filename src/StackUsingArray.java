public class StackUsingArray {
    int arr[];
    int size;
    int top = -1;
    public StackUsingArray(int size){
        this.size = size;
        this.arr = new int[size];
    }

    public void push(int data){
        if(top == arr.length-1)
            resize();
        top++;
        arr[top]=data;
        size--;
    }
    public int peek(){
        return arr[top];
    }

    public int getSize(){
        return top + 1;
    }
    public int pop(){
        //last element pop so top--
        int poppedVal = arr[top];
        top--;
        size++;
        return poppedVal;
    }

    public void printStack(){
        if (isEmpty())return;
        for (int i = top ; i >=0 ; i --){
            System.out.println(arr[i]);
        }
    }

    public void resize(){

            int newArr[] = new int[arr.length  * 2];
            for (int i = 0 ; i < arr.length ; i ++){
                newArr[i] = arr[i];
            }
            arr = newArr;

    }
    public boolean isEmpty(){
        return top == -1;
    }
    public static void main(String args[]){
        StackUsingArray sa = new StackUsingArray(1);
        sa.push(2);
        sa.push(3);
        sa.printStack();

        sa.pop();
        sa.printStack();
        System.out.println(sa.peek());
    }
}
