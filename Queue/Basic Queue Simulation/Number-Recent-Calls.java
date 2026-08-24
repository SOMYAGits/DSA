/*
Problem: Number of Recent Calls
Platform: LeetCode
Topic: Queue
Pattern: Basic Queue Simulation

Approach:
Add each request time to the queue.
Remove old requests outside the range [t-3000, t].
The queue size gives the number of recent requests.

Example:
Input:  ping(1), ping(100), ping(3001), ping(3002)
Output: 1, 2, 3, 3

Time Complexity: O(n) amortized
Reason: Each request is added and removed at most once.

Space Complexity: O(n)
Reason: Queue stores recent request times.
*/

import java.util.Queue;
import java.util.LinkedList;

public class RecentCounter {

    Queue<Integer> q;

    public RecentCounter() {
        q = new LinkedList<>();
    }

    public int ping(int t) {

        // Add current request
        q.offer(t);

        // Remove old requests
        while(!q.isEmpty() && q.peek() < (t - 3000)) {
            q.poll();
        }

        // Return recent request count
        return q.size();
    }

    public static void main(String[] args) {

        RecentCounter counter = new RecentCounter();

        System.out.println(counter.ping(1));
        System.out.println(counter.ping(100));
        System.out.println(counter.ping(3001));
        System.out.println(counter.ping(3002));
    }
}