/*
Problem: Final Prices With a Special Discount in a Shop
Platform: LeetCode
Topic: Stack
Pattern: Monotonic Increasing Stack

Approach:
Traverse the array from right to left.
Use a stack to find the first price on the right
that is smaller than or equal to the current price.

If the stack top is greater than the current price,
remove it because it cannot be the required discount.
The remaining stack top is the discount price.

Example:
Input:  [8, 4, 6, 2, 3]
Output: [4, 2, 4, 2, 3]

For 8:
Next smaller/equal price = 4
Final price = 8 - 4 = 4

For 4:
Next smaller/equal price = 2
Final price = 4 - 2 = 2

Time Complexity: O(n)
Reason: Each element is pushed into and popped from
the stack at most once.

Space Complexity: O(n)
Reason: The stack and answer array can store up to n elements.
*/

import java.util.Stack;
import java.util.Arrays;

public class FinalPrices {

    public static int[] finalPrices(int[] prices) {

        Stack<Integer> st = new Stack<>();

        int n = prices.length;
        int[] ans = new int[n];

        // Traverse from right to left
        for(int i = n - 1; i >= 0; i--) {

            // Remove prices that cannot be the discount
            while(!st.isEmpty() && prices[i] < st.peek()) {
                st.pop();
            }

            // Apply discount if available
            if(st.isEmpty()) {
                ans[i] = prices[i];
            }
            else {
                ans[i] = prices[i] - st.peek();
            }

            // Store current price for future elements
            st.push(prices[i]);
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] prices = {8, 4, 6, 2, 3};

        System.out.println("Original Prices: "
                + Arrays.toString(prices));

        int[] result = finalPrices(prices);

        System.out.println("Final Prices: "
                + Arrays.toString(result));
    }
}