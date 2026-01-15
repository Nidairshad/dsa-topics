package logical_data_Structures;

class Node{
    int data;
    Node next;
    Node prev;

    Node(int data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
public class DoublyLinkedList {
    static int size;
    static Node head;
    static Node tail;

    public static boolean isEmpty(){
        return  head==null;
    }
    public  void addFirst(int data){
        Node newNode = new Node(data);
        if (isEmpty())
        {head = tail = newNode;
        return;}
        newNode.next =head;
        head.prev = newNode;
        head = newNode;
        size++;
    }
    public  void addLast(int data){
        if (isEmpty()){
            addFirst(data);return;
        }
        Node newNode = new Node(data);
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;//store the ref
        size++;
    }
    public  void printForward(){
        if (isEmpty())return;
        Node currNode = head;
        while (currNode!=null){
            System.out.print(currNode.data+ "  ⇆ " );
            currNode = currNode.next;
        }
        System.out.print(" null ");
    }

    public  void printBackward(){
        if (isEmpty())return;
        Node currNode = tail;
        while (currNode!=null){
            System.out.print(currNode.data + " ⇆ ");

            currNode = currNode.prev;
        }
        System.out.print(" null ");
    }

    public void deleteFirst(){
        if (isEmpty())return;
        if (head == tail){
            head=tail=null;
            return;
        }
        head  = head.next;
        head.prev = null;
    }

    public void deleteLast(){
        if (isEmpty())return;
        if (head == tail){
            head=tail=null;
            return;
        }
        tail = tail.prev;
        tail.next = null;
    }

    //delete given value
    public int deleteKey(int key){
        if (isEmpty())return -1;
        Node currNode = head;
        boolean found = false;
        while (currNode.next!=null && found!=true){
            if (currNode.data == key)
                currNode = currNode.next;
                if (head!=null) head.prev = null;
                System.out.println(key + " deleted ");
                return key;
            }
            //traverse to find node
            while (currNode!=null && currNode.data!=key){
                currNode = currNode.next;
            }
            if (currNode == null){
                System.out.println("key not found");
                return -1;
            }
            if (currNode.next == null){
                tail = currNode.prev;
            }
            if (currNode.next!=null) currNode.next.prev = currNode.prev;
            if (currNode.prev!=null) currNode.prev.next = currNode.next;
            System.out.println("key deleted");
            return key;
        }


    public static void main(String args[]){
        DoublyLinkedList dll = new DoublyLinkedList();
        dll.addFirst(12);
        dll.addFirst(13);
        dll.printBackward();
        dll.deleteKey(12);
    }
}
