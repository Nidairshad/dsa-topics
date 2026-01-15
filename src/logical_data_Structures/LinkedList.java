package logical_data_Structures;

//remember singly linked list only stores same type of datatypes element
public class  LinkedList {
    static Node head;
    private static int size;

    static class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            next = null;
            size++;
        }
    }

    void addFirst(String data) {
        Node newNode = new Node(data);
        if (isEmpty()) {
            head = newNode;
            return;
        } else {
            newNode.next = head;
            head = newNode;
        }
    }

    public void addLast(String data) {

        Node newNode = new Node(data);
        if (isEmpty()) {
            head = newNode;
            return;
        } else {
            Node currNode = head;
            while (currNode.next != null) {
                currNode = currNode.next;
            }
            currNode.next = newNode;
        }
    }

    public void deleteFirst() {
        if (isEmpty()) {
            return;//corner case
        }
        size--;
        head = head.next;

    }

    public void deleteLast() {
        if (isEmpty()) {
            return;
        }
        size--;
        if (head.next == null) { //only one element present in list
            head = null;
            return;
        }//corner case
        else {
            Node secondlastNode = head;
            Node lastNode = head.next;
            while (lastNode.next != null) {
                lastNode = lastNode.next;
                secondlastNode = secondlastNode.next;
            }
            secondlastNode = null;
            secondlastNode.next=null;
        }
    }

    public boolean isEmpty() {
        if (head == null) {
            //System.out.println("list is empty");
            return true;
        }
        return false;
    }

    public void printList(){
        if (isEmpty()){
            System.out.println("list is empty");
        }
        else{
            Node currNode = head;
            while (currNode!=null){
                System.out.print(currNode.data+" -> ");
                currNode = currNode.next;

            }
            System.out.print("null");
        }
    }

public void reverseIterate(){
        if(isEmpty() || head.next == null){
            return;
        }
        Node prevNode = head;
        Node currNode = head.next;
        while(currNode !=null){
            Node nextNode = currNode.next;
            currNode.next = prevNode;

            //update
            prevNode = currNode;
            currNode = nextNode;
        }
        head.next = null;
        head = prevNode;
    }

    public Node reverseRecursive(Node head){
        if (isEmpty()){
            return null;
        }
        if(head.next==null){
            return head;
        }
        Node newHead = reverseRecursive(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }
    public static void main(String args[]) {
        LinkedList list = new LinkedList();
        list.addFirst("this");
        list.printList();
        System.out.println();

        list.addFirst("is");
        list.printList();
        System.out.println();

        list.reverseIterate();
        list.printList();

        System.out.println();
        list.head = list.reverseRecursive(list.head);
        list.printList();

        System.out.println();
        list.head = list.reverseRecursive(list.head);
        list.printList();


    }
}

