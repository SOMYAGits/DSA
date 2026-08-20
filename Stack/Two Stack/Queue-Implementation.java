/*
Problem: Implement Queue using Stacks
Platform: LeetCode
Topic: Stack, Queue
Pattern: Two Stacks / Queue Simulation

Approach:
Use two stacks:
s1 -> stores queue elements.
s2 -> temporarily reverses the order.

For push:
Add the element to s1.

For pop:
Move all elements from s1 to s2.
The top of s2 is the front of the queue.
Remove it and move the remaining elements back to s1.

For peek:
Move elements to s2.
Check the top element.
Move elements back to s1.

Example:
push(1)
push(2)
push(3)

Queue: [1, 2, 3]

pop()  -> 1
peek() -> 2

Time Complexity:
push() -> O(1)
pop()  -> O(n)
peek() -> O(n)
empty() -> O(1)

Space Complexity: O(n)
Reason: Two stacks together can store n elements.
*/

import java.util.Stack;

public class MyQueue {

    private Stack<Integer> s1;
    private Stack<Integer> s2;

    // Constructor
    public MyQueue() {

        s1 = new Stack<>();
        s2 = new Stack<>();
    }

    // Add element to queue
    public void push(int x) {

        s1.push(x);
    }

    // Remove and return front element
    public int pop() {

        // Reverse order using s2
        while(!s1.isEmpty()) {
            s2.push(s1.pop());
        }

        int x = s2.pop();

        // Restore elements
        while(!s2.isEmpty()) {
            s1.push(s2.pop());
        }

        return x;
    }

    // Return front element
    public int peek() {

        // Reverse order using s2
        while(!s1.isEmpty()) {
            s2.push(s1.pop());
        }

        int x = s2.peek();

        // Restore elements
        while(!s2.isEmpty()) {
            s1.push(s2.pop());
        }

        return x;
    }

    // Check whether queue is empty
    public boolean empty() {

        return s1.isEmpty();
    }

    public static void main(String[] args) {

        MyQueue queue = new MyQueue();
        
        queue.push(1);
        queue.push(2);
        queue.push(3);

        System.out.println("Queue after push: 1, 2, 3");

        System.out.println("Peek: " + queue.peek());

        System.out.println("Pop: " + queue.pop());

        System.out.println("Peek after pop: " + queue.peek());

        System.out.println("Is Queue Empty? " + queue.empty());
    }
}