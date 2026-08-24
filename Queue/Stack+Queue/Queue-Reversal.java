/*
Problem: Reverse a Queue
Platform: GeeksforGeeks
Topic: Queue
Pattern: Stack+Queue Pattern

Approach:
Move all queue elements into a stack.
Stack reverses their order.
Move elements back from stack to queue.

Example:
Input:  [1, 2, 3, 4]
Output: [4, 3, 2, 1]

Time Complexity: O(n)
Reason: Each element is moved from queue to stack and back once.

Space Complexity: O(n)
Reason: Stack stores all n elements.
*/

import java.util.Queue;
import java.util.LinkedList;
import java.util.Stack;

public class ReverseQueue {

    public static void reverseQueue(Queue<Integer> q) {

        Stack<Integer> st = new Stack<>();

        // Move queue elements to stack
        while(!q.isEmpty()) {
            st.push(q.poll());
        }

        // Move reversed elements back
        while(!st.isEmpty()) {
            q.offer(st.pop());
        }
    }

    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        q.offer(1);
        q.offer(2);
        q.offer(3);
        q.offer(4);

        System.out.println("Original Queue: " + q);

        reverseQueue(q);

        System.out.println("Reversed Queue: " + q);
    }
}