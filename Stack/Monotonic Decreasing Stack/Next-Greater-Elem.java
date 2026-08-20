/*
Problem: Next Greater Element I
Platform: LeetCode
Topic: Stack
Pattern: Monotonic Decreasing Stack 

Approach:
Traverse nums2 from right to left using a stack.
Remove smaller elements and keep the next greater element.
Store the NGE of each element in an array.
Then find each nums1 element in nums2 and get its NGE.

Example:
Input:  nums1 = [4,1,2], nums2 = [1,3,4,2]
Output: [-1,3,-1]

Time Complexity: O(n + m*n)
Reason: NGE takes O(n), but nums1 searches nums2
using nested loops.

Space Complexity: O(n)
Reason: Stack and NGE array use O(n) space.
*/

import java.util.Stack;
import java.util.Arrays;

public class NextGreaterElement {

    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {

        Stack<Integer> st = new Stack<>();

        int n = nums2.length;
        int[] nge = new int[n];

        // Find NGE for every element of nums2
        for(int i = n - 1; i >= 0; i--) {

            while(!st.isEmpty() && st.peek() < nums2[i]) {
                st.pop();
            }

            if(st.isEmpty()) {
                nge[i] = -1;
            }
            else {
                nge[i] = st.peek();
            }

            st.push(nums2[i]);
        }

        int m = nums1.length;
        int[] ans = new int[m];

        // Find NGE for elements of nums1
        for(int i = 0; i < m; i++) {

            for(int j = 0; j < nums2.length; j++) {

                if(nums1[i] == nums2[j]) {
                    ans[i] = nge[j];
                    break;
                }
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] nums1 = {4, 1, 2};
        int[] nums2 = {1, 3, 4, 2};

        System.out.println("Nums1: "
                + Arrays.toString(nums1));

        System.out.println("Nums2: "
                + Arrays.toString(nums2));

        int[] result = nextGreaterElement(nums1, nums2);

        System.out.println("Next Greater Elements: "
                + Arrays.toString(result));
    }
}