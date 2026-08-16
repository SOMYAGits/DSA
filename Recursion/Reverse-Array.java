/*
Problem: Reverse an Array using Recursion
Platform: Self Practice
Topic: Arrays, Recursion
Pattern: Two Pointers + Recursion

Approach:
Use two pointers: left and right.
Swap the elements at both positions.
Move left forward and right backward.
Repeat until left >= right.

Example:
Input:  [1, 2, 3, 4, 5]
Output: [5, 4, 3, 2, 1]

Base Case:
If left >= right, stop the recursion.

Time Complexity: O(n)
Reason: Each element is visited once.

Space Complexity: O(n)
Reason: Recursive calls use O(n) stack space.
*/

import java.util.Arrays;

public class Reverse_Array {

    public static void reverseArray(int left, int right, int[] arr) {

        if(left >= right)
            return;

        // Swap elements
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        // Move both pointers
        reverseArray(left + 1, right - 1, arr);
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};

        System.out.println("Original Array: "
                + Arrays.toString(arr));

        reverseArray(0, arr.length - 1, arr);

        System.out.println("Reversed Array: "
                + Arrays.toString(arr));
    }
}