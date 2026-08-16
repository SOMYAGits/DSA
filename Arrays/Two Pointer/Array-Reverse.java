/*
Problem: Reverse an Array
Platform: GFG
Topic: Arrays
Pattern: Two Pointers

Approach:
Use two pointers: start and end.
Swap the elements at start and end.
Move start forward and end backward.
Repeat until start >= end.

Example:
Input:  [1, 2, 3, 4, 5]
Output: [5, 4, 3, 2, 1]

Time Complexity: O(n)
Reason: Each element is visited at most once.

Space Complexity: O(1)
Reason: Only a few extra variables are used for swapping.
*/

import java.util.Arrays;

public class ReverseArray {

    public static void reverseArray(int arr[]) {

        int start = 0;
        int end = arr.length - 1;
        int temp;

        while(start < end) {

            temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 4, 5};

        System.out.println("Original Array:");
        System.out.println(Arrays.toString(arr));

        reverseArray(arr);

        System.out.println("Reversed Array:");
        System.out.println(Arrays.toString(arr));
    }
}
