/*
Problem: Next Smaller Element
Platform: GeeksforGeeks
Topic: Stack
Pattern: Monotonic Increasing Stack

Approach:
Traverse the array from right to left.
Use a stack to find the first smaller element on the right.

For every element:
1. Remove elements from the stack that are greater than
   or equal to the current element.
2. If the stack is empty, no smaller element exists -> -1.
3. Otherwise, stack top is the next smaller element.
4. Push the current element into the stack.

Example:
Input:  [4, 8, 5, 2, 25]
Output: [2, 5, 2, -1, -1]

Time Complexity: O(n)
Reason: Each element is pushed and popped at most once.

Space Complexity: O(n)
Reason: The stack and answer array can store up to n elements.
*/

import java.util.ArrayList;
import java.util.Stack;

public class NextSmallerElement {

    static ArrayList<Integer> nextSmallerEle(int[] arr) {

        ArrayList<Integer> arrlist = new ArrayList<>();
        Stack<Integer> st = new Stack<>();

        int n = arr.length;
        int[] ans = new int[n];

        // Traverse from right to left
        for(int i = n - 1; i >= 0; i--) {

            // Remove elements that are not smaller
            while(!st.isEmpty() && arr[i] <= st.peek()) {
                st.pop();
            }

            // Find next smaller element
            if(st.isEmpty()) {
                ans[i] = -1;
            }
            else {
                ans[i] = st.peek();
            }

            // Push current element
            st.push(arr[i]);
        }

        // Convert array to ArrayList
        for(int x : ans) {
            arrlist.add(x);
        }

        return arrlist;
    }

    public static void main(String[] args) {

        int[] arr = {4, 8, 5, 2, 25};

        System.out.print("Input Array: ");

        for(int x : arr) {
            System.out.print(x + " ");
        }

        System.out.println();

        ArrayList<Integer> result = nextSmallerEle(arr);

        System.out.println("Next Smaller Elements: " + result);
    }
}