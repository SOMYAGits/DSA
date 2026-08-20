/*
Problem: 132 Pattern
Platform: LeetCode
Topic: Stack
Pattern: Monotonic Decreasing Stack

Approach:
Traverse from right to left.
Use a decreasing stack to find the "2" value.
Store the possible "3" value in third.
If nums[i] < third, a 132 pattern exists.

Example:
Input:  [3,1,4,2]
Output: true
Pattern: 1 < 2 < 4

Time Complexity: O(n)
Reason: Each element is pushed and popped at most once.

Space Complexity: O(n)
Reason: Stack can store up to n elements.
*/

import java.util.Stack;

public class Find132Pattern {

    public static boolean find132pattern(int[] nums) {

        int third = Integer.MIN_VALUE;
        int n = nums.length;

        Stack<Integer> st = new Stack<>();

        // Traverse from right to left
        for(int i = n - 1; i >= 0; i--) {

            // Find possible "2" and update "3"
            while(!st.isEmpty() && nums[i] > st.peek()) {
                third = st.pop();
            }

            // nums[i] acts as "1"
            if(nums[i] < third) {
                return true;
            }

            st.push(nums[i]);
        }

        return false;
    }

    public static void main(String[] args) {

        int[] nums = {3, 1, 4, 2};

        System.out.print("Input Array: ");

        for(int x : nums) {
            System.out.print(x + " ");
        }

        System.out.println();

        boolean result = find132pattern(nums);

        System.out.println("132 Pattern Exists: " + result);
    }
}