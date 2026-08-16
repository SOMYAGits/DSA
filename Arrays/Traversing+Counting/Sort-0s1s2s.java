/*
Problem: Sort Colors
Platform: LeetCode
Topic: Arrays
Pattern: Counting

Approach:
Count the number of 0s, 1s, and 2s.
Then overwrite the array with all 0s, followed by 1s,
and then 2s.

Example:
Input:  [2, 0, 2, 1, 1, 0]
Output: [0, 0, 1, 1, 2, 2]

Time Complexity: O(n)
Reason: The array is traversed once for counting and
again for placing the elements.

Space Complexity: O(1)
Reason: Only counters and an index are used.

Note:
This is the Counting approach. Another optimized approach
is the Dutch National Flag algorithm using Three Pointers.
*/

import java.util.Arrays;

public class SortColors {

    public static void sortColors(int[] nums) {

        int zero = 0;
        int one = 0;
        int two = 0;

        // Count 0s, 1s and 2s
        for(int i = 0; i < nums.length; i++) {

            if(nums[i] == 0) {
                zero++;
            }

            if(nums[i] == 1) {
                one++;
            }

            if(nums[i] == 2) {
                two++;
            }
        }

        int index = 0;

        // Place all 0s
        while(zero > 0) {
            nums[index] = 0;
            index++;
            zero--;
        }

        // Place all 1s
        while(one > 0) {
            nums[index] = 1;
            index++;
            one--;
        }

        // Place all 2s
        while(two > 0) {
            nums[index] = 2;
            index++;
            two--;
        }
    }

    public static void main(String[] args) {

        int[] nums = {2, 0, 2, 1, 1, 0};

        System.out.println("Original Array: "
                + Arrays.toString(nums));

        sortColors(nums);

        System.out.println("Sorted Colors: "
                + Arrays.toString(nums));
    }
}