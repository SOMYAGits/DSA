/*
Problem: Reverse First K Elements of Queue
Platform: GeeksforGeeks
Topic: Queue
Pattern: Stack+Queue Pattern

Approach:
Move the first k elements into a stack.
Move them back to the queue in reversed order.
Rotate the remaining elements to the back.

Example:
Input:  [1, 2, 3, 4, 5], k = 3
Output: [3, 2, 1, 4, 5]

Time Complexity: O(n)
Reason: Each element is processed a constant number of times.

Space Complexity: O(k)
Reason: Stack stores only the first k elements.
*/

import java.util.Queue;
import java.util.LinkedList;
import java.util.Stack;

public class ReverseFirstK {

    public static Queue<Integer> reverseFirstK(Queue<Integer> q, int k) {

        Stack<Integer> st = new Stack<>();

        int n = q.size();

        // If k is greater than queue size
        if(k > n) {
            return q;
        }

        // Move first k elements to stack
        for(int i = 0; i < k; i++) {
            st.push(q.poll());
        }

        // Add reversed elements back
        while(!st.isEmpty()) {
            q.offer(st.pop());
        }

        // Move remaining elements to the back
        for(int i = 0; i < n - k; i++) {
            q.offer(q.poll());
        }

        return q;
    }

    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        q.offer(1);
        q.offer(2);
        q.offer(3);
        q.offer(4);
        q.offer(5);

        int k = 3;

        System.out.println("Original Queue: " + q);

        Queue<Integer> result = reverseFirstK(q, k);

        System.out.println("After Reversing First "
                + k + " Elements: " + result);
    }
}