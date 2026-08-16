/*
Problem: Rotate Array
Platform: LeetCode
Topic: Arrays
Pattern: Two Pointers + Array Reversal

Approach:
First reverse the complete array.
Then reverse the first k elements.
Finally reverse the remaining elements.
Use k % n to handle k greater than array length.

Example:
Input:  [1, 2, 3, 4, 5, 6, 7], k = 3
Output: [5, 6, 7, 1, 2, 3, 4]

Time Complexity: O(n)
Reason: Each element is reversed a constant number of times.

Space Complexity: O(1)
Reason: Rotation is done in-place using only a temporary variable.
*/

import java.util.Arrays;

public class RotateArray {

    public static void rotate(int[] nums, int k) {

        int n = nums.length;

        k = k % n;

        // Reverse complete array
        reverseArr(nums, 0, n - 1);

        // Reverse first k elements
        reverseArr(nums, 0, k - 1);

        // Reverse remaining elements
        reverseArr(nums, k, n - 1);
    }

    public static void reverseArr(int[] nums, int start, int end) {

        while(start < end) {

            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;

            start++;
            end--;
        }
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3, 4, 5, 6, 7};

        int k = 3;

        System.out.println("Original Array: " + Arrays.toString(nums));

        rotate(nums, k);

        System.out.println("Array after rotating by " + k + ":");
        System.out.println(Arrays.toString(nums));
    }
}