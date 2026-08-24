/*
Problem: Interleave the First Half of the Queue with the Second Half
Platform: GeeksforGeeks
Topic: Queue
Pattern: Basic Queue Simulation

Approach:
Split the queue into two equal halves.
Take one element alternately from each half.
Store the interleaved elements back into the original queue.

Example:
Input:  [1, 2, 3, 4]
Output: [1, 3, 2, 4]

Time Complexity: O(n)
Reason: Each element is moved a constant number of times.

Space Complexity: O(n)
Reason: Extra queues store the elements.
*/

import java.util.Queue;
import java.util.LinkedList;

public class RearrangeQueue {

    public static void rearrangeQueue(Queue<Integer> q) {

        int n = q.size();

        Queue<Integer> q1 = new LinkedList<>();
        Queue<Integer> q2 = new LinkedList<>();

        // Store first half
        for(int i = 0; i < n / 2; i++) {
            q1.offer(q.poll());
        }

        // Store second half
        for(int i = n / 2; i < n; i++) {
            q2.offer(q.poll());
        }

        Queue<Integer> result = new LinkedList<>();

        // Interleave both halves
        while(!q1.isEmpty() && !q2.isEmpty()) {
            result.offer(q1.poll());
            result.offer(q2.poll());
        }

        // Put result back into original queue
        while(!result.isEmpty()) {
            q.offer(result.poll());
        }
    }

    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        q.offer(1);
        q.offer(2);
        q.offer(3);
        q.offer(4);

        System.out.println("Original Queue: " + q);

        rearrangeQueue(q);

        System.out.println("Rearranged Queue: " + q);
    }
}