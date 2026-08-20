/*
Problem: Sum of Subarray Minimums
Platform: LeetCode
Topic: Stack
Pattern: Monotonic Increasing Stack 

Approach:
Find previous and next smaller elements for each element.
Contribution = arr[i] × left × right.
Add all contributions to get the answer.

Example:
Input:  [3,1,2,4]
Output: 17

Time Complexity: O(n)
Reason: Each element is pushed and popped at most once.

Space Complexity: O(n)
Reason: Arrays and stack use O(n) space.
*/

import java.util.Stack;

public class SumSubarrayMins {

    public static int sumSubarrayMins(int[] arr) {

        int n = arr.length;
        int[] prevSmaller = new int[n];
        int[] nextSmaller = new int[n];

        long mod = 1000000007;
        long ans = 0;

        Stack<Integer> st = new Stack<>();

        // Find Previous Smaller Element
        for(int i = 0; i < n; i++) {

            while(!st.isEmpty() && arr[i] < arr[st.peek()]) {
                st.pop();
            }

            if(st.isEmpty()) {
                prevSmaller[i] = -1;
            }
            else {
                prevSmaller[i] = st.peek();
            }

            st.push(i);
        }

        st.clear();

        // Find Next Smaller Element
        for(int i = n - 1; i >= 0; i--) {

            while(!st.isEmpty() && arr[i] <= arr[st.peek()]) {
                st.pop();
            }

            if(st.isEmpty()) {
                nextSmaller[i] = n;
            }
            else {
                nextSmaller[i] = st.peek();
            }

            st.push(i);
        }

        // Calculate contribution of each element
        for(int i = 0; i < n; i++) {

            long left = i - prevSmaller[i];
            long right = nextSmaller[i] - i;

            long contribution =
                    (arr[i] * left * right) % mod;

            ans = (ans + contribution) % mod;
        }

        return (int) ans;
    }

    public static void main(String[] args) {

        int[] arr = {3, 1, 2, 4};

        System.out.print("Input Array: ");

        for(int x : arr) {
            System.out.print(x + " ");
        }

        System.out.println();

        int result = sumSubarrayMins(arr);

        System.out.println("Sum of Subarray Minimums: " + result);
    }
}