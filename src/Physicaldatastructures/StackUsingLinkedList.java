package Physicaldatastructures;

public class StackUsingLinkedList {
    //singly linkedlist
    //doesnt require size
    Node top;

    class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            next = null;
        }
    }
    StackUsingLinkedList(){
        this.top = null;
    }
    boolean isEmpty(){return top==null;}

    void push(int data){
        Node newNode= new Node(data);
        newNode.next = top;
        top=newNode;
    }

    int pop(){
        //remove last in
        if (isEmpty())return -1;

        int data = top.data;
        top = top.next;
        return data;
    }

    void printStack(){
        if(isEmpty())return;
        Node tempNode = top;
        while(tempNode!=null){
            System.out.println(tempNode.data);
            tempNode = tempNode.next;
        }
    }

     int peek(){
        if (isEmpty()) return -1;
        return top.data;
    }

    public static void main(String args[]){
        StackUsingLinkedList sll = new StackUsingLinkedList();

        sll.push(1);
        sll.push(2);
        sll.printStack();

        System.out.println(sll.pop());
        System.out.println(sll.peek());
        sll.printStack();
    }
}
