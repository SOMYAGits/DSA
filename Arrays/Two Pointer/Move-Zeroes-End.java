/*
Problem: Move Zeroes To End Of Array
Platform: LeetCode
Topic: Arrays
Pattern: Two Pointers + In-place Array Manipulation

Approach:
Use count to store the position of the next non-zero element.
Traverse the array and move all non-zero elements to the front.
Fill the remaining positions with zeroes.

Example:
Input:  [0, 1, 0, 3, 12]
Output: [1, 3, 12, 0, 0]

Time Complexity: O(n)
Reason: The array is traversed a constant number of times.

Space Complexity: O(1)
Reason: The array is modified in-place using only one extra variable.
*/

import java.util.Arrays;

public class MoveZeroes {

    public static void moveZeroes(int[] nums) {

        int count = 0;

        // Move non-zero elements to the front
        for(int i = 0; i < nums.length; i++) {

            if(nums[i] != 0) {
                nums[count] = nums[i];
                count++;
            }
        }

        // Fill remaining positions with zero
        while(count < nums.length) {
            nums[count] = 0;
            count++;
        }
    }

    public static void main(String[] args) {

        int[] nums = {0, 1, 0, 3, 12};

        System.out.println("Original Array: " + Arrays.toString(nums));

        moveZeroes(nums);

        System.out.println("Array after moving zeroes: "
                + Arrays.toString(nums));
    }
}