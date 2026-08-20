/*
Problem: Steps to Make Array Non-decreasing
Platform: LeetCode
Topic: Stack
Pattern: Monotonic Decreasing Stack

Approach:
Traverse from right to left.
Use a stack to store {value, steps}.
Pop smaller elements and calculate the number of
steps needed to remove them.
Keep the maximum steps as the answer.

Example:
Input:  [5,3,4,4,7,3,6,11,8,5,11]
Output: 3

Time Complexity: O(n)
Reason: Each element is pushed and popped at most once.

Space Complexity: O(n)
Reason: Stack can store up to n elements.
*/

import java.util.Stack;

public class TotalSteps {

    public static int totalSteps(int[] nums) {

        Stack<int[]> stack = new Stack<>();

        int n = nums.length;
        int ans = 0;

        // Traverse from right to left
        for(int i = n - 1; i >= 0; i--) {

            int count = 0;

            // Remove smaller elements
            while(!stack.isEmpty() &&
                  nums[i] > stack.peek()[0]) {

                count = Math.max(
                        count + 1,
                        stack.peek()[1]
                );

                stack.pop();
            }

            // Store maximum steps
            ans = Math.max(ans, count);

            // Store {value, steps}
            stack.push(new int[]{nums[i], count});
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] nums = {5, 3, 4, 4, 7, 3, 6, 11, 8, 5, 11};

        System.out.println("Input Array:");

        for(int x : nums) {
            System.out.print(x + " ");
        }

        System.out.println();

        int result = totalSteps(nums);

        System.out.println("Total Steps: " + result);
    }
}