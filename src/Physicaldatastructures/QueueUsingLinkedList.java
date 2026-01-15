package Physicaldatastructures;



class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class QueueUsingLinkedList {
    Node rear;
    Node front;

    public boolean isEmpty(){
        return front==null;
    }
    public void enqueue(int data){
        Node newNode = new Node(data);
        if (rear == null ){
            front = rear = newNode;
        }
        else {
            rear.next = newNode;
            newNode = rear;
        }
        System.out.println(data + " ENQUEUED");
    }

    public int dequeue(){//delete first
        if (isEmpty()) return -1;

        int remove = front.data;
        front = front.next;
        if (front == null ) rear = null;
        return remove;
    }

    public int peek(){
        if (isEmpty())return -1;
        return front.data;
    }

    public void printQueue(){

        //print forward
        Node currNode = front;
        while(currNode!=null){
            System.out.print(currNode.data + " - > ");
            currNode = currNode.next;
        }
        System.out.println("NULL");
    }

    /// //
    public int findMax(){
        int max = Integer.MIN_VALUE;
        Node currNode = front;
        while (currNode!=null)
        {
            int currVal = currNode.data;
            if (currVal > max) max=currVal;
            currNode = currNode.next;
        }
        return max;
    }
    public int sumQueue(){
        int sum = 0;
        Node currNode = front;
        while (currNode!=null)
        {
            int currVal = currNode.data;
            sum+=currVal;
            currNode = currNode.next;
        }
        return sum;
    }

    public int countElements(){
        int totalElements = 0 ;
        Node currNode = front;
        while(currNode!=null){
            if (currNode.data!=0) {
                totalElements++;
            }
            currNode = currNode.next;
        }
        return totalElements;
    }
    public static void main(String args[]){
        QueueUsingLinkedList qll = new QueueUsingLinkedList();
        qll.enqueue(10);
        qll.enqueue(15);

        System.out.println("MAXIMUM ELEMENT IN QUEUE:" + qll.findMax());
        System.out.println("SUM OF QUEUE: " + qll.sumQueue());
        System.out.println("TOTAL NUMBER OF ELEMENTS : " + qll.countElements());
        //System.out.println(qll.peek());
    }
}
