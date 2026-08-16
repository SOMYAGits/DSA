/*
Problem: Count Odd and Even Elements in an Array
Platform: GFG
Topic: Arrays
Pattern: Array Traversal + Counting

Approach:
Traverse the array once.
If an element is divisible by 2, count it as even.
Otherwise, count it as odd.
Return the counts as [odd, even].

Example:
Input:  [1, 2, 3, 4, 5, 6]
Output: [3, 3]

Time Complexity: O(n)
Reason: Each array element is checked once.

Space Complexity: O(1)
Reason: Only two counters are used.
*/

import java.util.Arrays;

public class CountOddEven {

    public static int[] countOddEven(int[] arr) {

        int countEven = 0;
        int countOdd = 0;

        for(int x : arr) {

            if(x % 2 == 0) {
                ++countEven;
            }
            else {
                ++countOdd;
            }
        }

        int[] result = {countOdd, countEven};

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6};

        System.out.println("Array: " + Arrays.toString(arr));

        int[] result = countOddEven(arr);

        System.out.println("Odd Count: " + result[0]);
        System.out.println("Even Count: " + result[1]);
    }
}