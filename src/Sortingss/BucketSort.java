package Sortingss;

class Node{
    int data;
    Node next;
}
public class BucketSort {

    static void bucketSort(int arr[]){
        int max = arr[0];
        for (int i = 0 ;i <arr.length ; i ++){
            if (arr[i] > max)
                max=arr[i];
        }
        Node buckets[] = new Node[max + 1];

        for (int i = 0 ; i < arr.length ; i ++){
           int value = arr[i];

           Node newNode = new Node();
           newNode.data = value;

           //insert node at head
            newNode.next = buckets[value];
            buckets[value] = newNode;

        }

        //reconstruct array
        int index = 0;
        for (int i = 0 ; i < buckets.length ; i ++){
            Node current = buckets[i];
            while (current!=null){
                current = current.next;
            }
        }

    }
}
