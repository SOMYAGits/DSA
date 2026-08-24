/*
Problem: Design Circular Queue
Platform: LeetCode
Topic: Queue
Pattern: Basic Queue Simulation

Approach:
Use an array with front and rear pointers.
Use % capacity to wrap around when reaching the end.
size tracks the number of elements in the queue.

Example:
Input: enQueue(1), enQueue(2), Rear(), deQueue(), Front()
Output: 2, 2

Time Complexity: O(1)
Reason: Every queue operation uses direct index access.

Space Complexity: O(k)
Reason: Array stores at most k elements.
*/

public class MyCircularQueue {

    private int[] arr;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public MyCircularQueue(int k) {

        arr = new int[k];
        front = 0;
        rear = 0;
        size = 0;
        capacity = k;
    }

    public boolean enQueue(int value) {

        // Check if queue is full
        if(isFull())
            return false;

        arr[rear] = value;

        // Move rear circularly
        rear = (rear + 1) % capacity;

        size++;

        return true;
    }

    public boolean deQueue() {

        // Check if queue is empty
        if(isEmpty())
            return false;

        // Move front circularly
        front = (front + 1) % capacity;

        size--;

        return true;
    }

    public int Front() {

        // Return front element
        if(isEmpty())
            return -1;

        return arr[front];
    }

    public int Rear() {

        // Return last element
        if(isEmpty())
            return -1;

        return arr[(rear - 1 + capacity) % capacity];
    }

    public boolean isEmpty() {

        // Check empty queue
        return size == 0;
    }

    public boolean isFull() {

        // Check full queue
        return size == capacity;
    }

    public static void main(String[] args) {

        MyCircularQueue queue = new MyCircularQueue(3);

        System.out.println(queue.enQueue(1)); // true
        System.out.println(queue.enQueue(2)); // true
        System.out.println(queue.enQueue(3)); // true
        System.out.println(queue.enQueue(4)); // false

        System.out.println("Rear: " + queue.Rear());   // 3
        System.out.println("Front: " + queue.Front()); // 1

        System.out.println(queue.deQueue()); // true

        System.out.println("Front: " + queue.Front()); // 2

        System.out.println(queue.enQueue(4)); // true

        System.out.println("Rear: " + queue.Rear()); // 4
    }
}