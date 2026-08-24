/*
Problem: Reveal Cards In Increasing Order
Platform: LeetCode
Topic: Queue
Pattern: Basic Queue Simulation

Approach:
Sort the cards first.
Store indices in a queue.
Place each smallest card at the front index,
then move the next index to the back.

Example:
Input:  [17,13,11,2,3,5,7]
Output: [2,13,3,11,5,17,7]

Time Complexity: O(n log n)
Reason: Sorting takes O(n log n), queue operations take O(n).

Space Complexity: O(n)
Reason: Queue and answer array store n elements.
*/

import java.util.Arrays;
import java.util.Queue;
import java.util.LinkedList;

public class DeckRevealedIncreasing {

    public static int[] deckRevealedIncreasing(int[] deck) {

        // Sort cards in increasing order
        Arrays.sort(deck);

        Queue<Integer> q = new LinkedList<>();

        int n = deck.length;
        int[] ans = new int[n];

        // Store all indices
        for(int i = 0; i < n; i++) {
            q.offer(i);
        }

        // Place cards using queue order
        for(int card : deck) {

            int idx = q.poll();

            // Put card at selected index
            ans[idx] = card;

            // Move next index to back
            if(!q.isEmpty()) {
                q.offer(q.poll());
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] deck = {17, 13, 11, 2, 3, 5, 7};

        System.out.println("Original Deck: "
                + Arrays.toString(deck));

        int[] result = deckRevealedIncreasing(deck);

        System.out.println("Result: "
                + Arrays.toString(result));
    }
}