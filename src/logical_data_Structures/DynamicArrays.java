package logical_data_Structures;

public class DynamicArrays {
    int size;       // number of elements currently in the array
    int[] arr;      // underlying array

    // Constructor: initialize array with given capacity
    DynamicArrays(int capacity) {
        this.size = 0;               // initially no elements
        this.arr = new int[capacity];
        for (int i = 0; i < arr.length; i++) arr[i] = -1; // mark empty slots
    }

    // Insert element at the first empty position
    void insertElement(int element) {
        // If array is full, resize
        if (size == arr.length) {
            resize();
        }

        arr[size] = element;
        size++;
        System.out.println("Element inserted at index: " + (size - 1));
    }

    // Insert element at a specific index
    void insertAtEmptyIndex(int index, int element) {
        if (index < 0 || index > size) {
            throw new ArrayIndexOutOfBoundsException("Invalid index");
        }

        // Resize if array is full
        if (size == arr.length) {
            resize();
        }

        // Shift elements right to make space
        for (int i = size; i > index; i--) {
            arr[i] = arr[i - 1];
        }

        arr[index] = element;
        size++;
        System.out.println("Inserted successfully at index " + index);
    }

    // Remove element by value
    void remove(int element) {
        if (isEmpty()) {
            System.out.println("Array is empty");
            return;
        }

        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (arr[i] == element) {
                found = true;

                if (found) {
                    // Shift elements left to fill the removed spot
                    for (int j = i; j < size - 1; j++) {
                        arr[j] = arr[j + 1];
                    }

                    arr[size - 1] = -1; // mark last element empty
                    size--;
                    System.out.println(element + " -> deleted");
                    break; // remove only first occurrence
                }
            }
        }

        if (!found) {
            System.out.println("Could not find the element");
        }
    }

    // Resize the array (double the capacity)
    void resize() {
        int newArr[] = new int[arr.length * 2];
        for (int i = 0; i < size; i++) newArr[i] = arr[i]; // copy only actual elements
        for (int i = size; i < newArr.length; i++) newArr[i] = -1; // mark empty slots
        arr = newArr;
        System.out.println("Array resized to " + arr.length);
    }

    // Check if array is empty
    boolean isEmpty() {
        return size == 0;
    }

    // Display the array
    void displayArray() {
        if (isEmpty()) {
            System.out.println("Array is empty");
            return;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Main method to test
    public static void main(String[] args) {
        DynamicArrays myArr = new DynamicArrays(3);

        myArr.remove(1);                // Array is empty

        myArr.insertElement(2);         // index 0
        myArr.insertElement(3);         // index 1

        myArr.insertAtEmptyIndex(2, 5); // insert at index 2
        myArr.displayArray();           // 2 3 5 -1 -1 -1

        myArr.insertElement(7);         // index 3
        myArr.insertElement(9);         // index 4 → triggers resize
        myArr.displayArray();           // shows resized array with all elements

        myArr.remove(5);
        myArr.displayArray();

        myArr.remove(7);
        myArr.displayArray();
    }
}
