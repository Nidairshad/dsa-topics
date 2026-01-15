public class LinkedList {
    Node head;
    static int size;

    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public boolean isEmpty(){
        return head ==null;
    }
    public void addFirst(int data){

        Node newNode = new Node(data);
        newNode.next = this.head;
        head = newNode;
    }

    public void addLast(int data){
        Node lastNode = new Node(data);
        Node currNode = head;
        if (isEmpty()){
           head = lastNode;
           return;
        }
        while (currNode.next!=null){
            currNode = currNode.next;
        }
        currNode.next= lastNode;

    }

    public void printNode(){
        if (isEmpty()){
            System.out.println("list is empty");
            return;
        }

        Node currNode = head;

        while (currNode!=null){
            System.out.print(currNode.data + " -> ");
           currNode = currNode.next;
        }
        System.out.println("null");
    }

    public void removeFirst(){
        if (isEmpty())return;
        Node currNode = head;
        head = head.next;

    }

    public void removeLast(){
        if(isEmpty())return;

        Node secondLastNode = head;
        Node lastNode = head.next;
        while (lastNode.next!=null){
            secondLastNode= lastNode;
            lastNode = lastNode.next;
        }
        secondLastNode.next = null;
        size--;
    }
    public static void main(String args[]){
        LinkedList ll = new LinkedList();
        ll.addFirst(1);
        ll.printNode();

        System.out.println();
        ll.addLast(2);
        ll.printNode();

        System.out.println();
        ll.removeFirst();
        ll.printNode();
        System.out.println();
        ll.addLast(3);
        ll.printNode();
        ll.removeLast();
        ll.printNode();
    }
}
