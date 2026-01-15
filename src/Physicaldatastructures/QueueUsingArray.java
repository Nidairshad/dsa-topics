package Physicaldatastructures;
//singly queue ->front last element pushed = head ,  rear = tail
//fifo insert from rear delete from front
//insert enqueue , delete dequeue
/*pesudocode :
enqueue(value):
if queue is full resize()
else insert at rear
update rear ++;

dequeue(value)
if queue is empty
return;
else
delete from front //fifo
shift all elements left

peek()
return element at front

resize()
create new array with double size
copy elements

isEmpty()
return size==0

printQueue():
print from front to rear
 */
public class QueueUsingArray {
     int[] arr;
     int size;
    int rear;//tail
    int front;//head
    public QueueUsingArray(int capacity){
        this.arr = new int[capacity];
        this.size = 0 ;
        this.rear=-1;
        this.front = -1;
    }

    //isEmpty
    public boolean isEmpty(){
        return size ==0;
    }

    //resize
    public  void resize(){
        int newSize = arr.length *2;
        int newArr[] = new int[newSize];//make new array of orignal aray double size
        for (int i = 0 ; i < size ; i ++){
            newArr[i] = arr[i];
        }
        arr = newArr;
    }
    //enqueue
    public void enqueue(int value){
        if (size == arr.length) {
            resize();
        }
        rear++;
        arr[rear] = value;
        size++;

        System.out.println(value + " enqueued");
    }

    //dequeue
    public void dequeue(){
        if (isEmpty()){
            System.out.println("queue is empty,QUEUE UNDERFLOW");
            return;
        }
        int removed = arr[0]; //remove from first

        //shifting
        for (int i = 0; i < size -1; i ++){
            arr[i] = arr[i+1];
        }

        rear --; //adjust the rear after deleting ->shifting the hwole array
        size--;
        System.out.println(removed + " dequeued");

    }

    public int peek(){
        return arr[front];
    }

    public void printQueue(){
        for (int i = 0 ; i < arr.length ; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String args[]){
        QueueUsingArray queue = new QueueUsingArray(3);
        queue.enqueue(23);
        queue.enqueue(43);
        queue.enqueue(144);
        queue.enqueue(111);
        queue.printQueue();
        queue.dequeue();
        queue.printQueue();
       // queue.peek();
        //queue.printQueue();
    }
}
