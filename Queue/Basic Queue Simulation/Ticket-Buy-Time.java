/*
Problem: Time Needed to Buy Tickets
Platform: LeetCode
Topic: Queue
Pattern: Basic Queue Simulation

Approach:
Store each person's index in the queue.
Give one ticket to the person at the front.
If tickets are still needed, add them back to the queue.
Stop when person k gets their last ticket.

Example:
Input: tickets = [2,3,2], k = 2
Output: 6

Time Complexity: O(sum of tickets)
Reason: Each ticket purchase takes one queue operation.

Space Complexity: O(n)
Reason: Queue stores the indices of n people.
*/

import java.util.Queue;
import java.util.LinkedList;

public class TimeRequiredToBuy {

    public static int timeRequiredToBuy(int[] tickets, int k) {

        Queue<Integer> q = new LinkedList<>();

        int time = 0;
        int person = 0;

        // Add all people to queue
        for(int i = 0; i < tickets.length; i++) {
            q.offer(i);
        }

        // Simulate ticket buying
        while(!q.isEmpty()) {

            person = q.poll();

            // Person buys one ticket
            tickets[person]--;
            time++;

            // Add person again if tickets remain
            if(tickets[person] > 0) {
                q.offer(person);
            }

            // Stop when person k gets all tickets
            if(person == k && tickets[person] == 0) {
                return time;
            }
        }

        return time;
    }

    public static void main(String[] args) {

        int[] tickets = {2, 3, 2};
        int k = 2;

        int result = timeRequiredToBuy(tickets, k);

        System.out.println("Time Required: " + result);
    }
}