/*
Problem: Daily Temperatures
Platform: LeetCode
Topic: Stack
Pattern: Monotonic Decreasing Stack

Approach:
Traverse from right to left.
Use a stack of indices to find the next warmer day.
Pop days with temperature <= current temperature.
The difference between indices gives the number of days.

Example:
Input:  [73,74,75,71,69,72,76,73]
Output: [1,1,4,2,1,1,0,0]

Time Complexity: O(n)
Reason: Each index is pushed and popped at most once.

Space Complexity: O(n)
Reason: Stack and answer array use O(n) space.
*/

import java.util.Stack;
import java.util.Arrays;

public class DailyTemperatures {

    public static int[] dailyTemperatures(int[] temperatures) {

        Stack<Integer> st = new Stack<>();
        int n = temperatures.length;
        int[] ans = new int[n];

        // Traverse from right to left
        for(int i = n - 1; i >= 0; i--) {

            // Remove days that are not warmer
            while(!st.isEmpty() &&
                  temperatures[i] >= temperatures[st.peek()]) {
                st.pop();
            }

            if(st.isEmpty()) {
                ans[i] = 0;
            }
            else {
                // Difference between day indices
                ans[i] = st.peek() - i;
            }

            // Store current index
            st.push(i);
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] temperatures = {73, 74, 75, 71, 69, 72, 76, 73};

        System.out.println("Temperatures: "
                + Arrays.toString(temperatures));

        int[] result = dailyTemperatures(temperatures);

        System.out.println("Days Until Warmer Temperature: "
                + Arrays.toString(result));
    }
}