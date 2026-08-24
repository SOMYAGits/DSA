/*
Problem: Implement Queue using Stacks
Platform: LeetCode
Topic: Queue
Pattern: Basic Queue Simulation

Approach:
Use two stacks to simulate FIFO behavior.
s1 stores elements normally.
For pop/peek, move elements to s2 to access the oldest element,
then move them back to s1.

Example:
Input: push(1), push(2), push(3), pop()
Output: 1

Time Complexity: O(n)
Reason: pop() and peek() may move n elements between stacks.

Space Complexity: O(n)
Reason: Two stacks store all queue elements.
*/

import java.util.Stack;

public class MyQueue {

    private Stack<Integer> s1;
    private Stack<Integer> s2;

    public MyQueue() {
        s1 = new Stack<>();
        s2 = new Stack<>();
    }

    public void push(int x) {

        // Add element to queue
        s1.push(x);
    }

    public int pop() {

        // Move elements to get oldest element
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

    public int peek() {

        // Move elements to get oldest element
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

    public boolean empty() {

        // Check whether queue is empty
        return s1.isEmpty();
    }

    public static void main(String[] args) {

        MyQueue queue = new MyQueue();

        queue.push(1);
        queue.push(2);
        queue.push(3);

        System.out.println("Front: " + queue.peek());
        System.out.println("Removed: " + queue.pop());
        System.out.println("Removed: " + queue.pop());
        System.out.println("Is Empty: " + queue.empty());
    }
}