/*
Problem: Next Greater Element II
Platform: LeetCode
Topic: Stack
Pattern: Monotonic Decreasing Stack 

Approach:
Traverse the array twice from right to left to simulate
a circular array.
Use a stack to find the next greater element.
Use i % n to access elements circularly.

Example:
Input:  [1,2,1]
Output: [2,-1,2]

Time Complexity: O(n)
Reason: Each element is pushed and popped at most once.

Space Complexity: O(n)
Reason: Stack and answer array use O(n) space.
*/

import java.util.Stack;
import java.util.Arrays;

public class NextGreaterElements {

    public static int[] nextGreaterElements(int[] nums) {

        Stack<Integer> st = new Stack<>();

        int n = nums.length;
        int m = 2 * n;

        int[] ans = new int[n];

        // Traverse twice for circular array
        for(int i = m - 1; i >= 0; i--) {

            // Remove smaller or equal elements
            while(!st.isEmpty() && st.peek() <= nums[i % n]) {
                st.pop();
            }

            if(st.isEmpty()) {
                ans[i % n] = -1;
            }
            else {
                ans[i % n] = st.peek();
            }

            // Store current element
            st.push(nums[i % n]);
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 1};

        System.out.println("Input: "
                + Arrays.toString(nums));

        int[] result = nextGreaterElements(nums);

        System.out.println("Next Greater Elements: "
                + Arrays.toString(result));
    }
}