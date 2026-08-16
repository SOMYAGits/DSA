/*
Problem: Search an Element in an Array
Platform: GFG
Topic: Arrays
Pattern: Linear Search

Approach:
Traverse the array from left to right.
Compare each element with x.
If found, return its index.
If not found, return -1.

Example:
Input:  [10, 20, 30, 40], x = 30
Output: 2

Time Complexity: O(n)
Reason: In the worst case, all n elements are checked.

Space Complexity: O(1)
Reason: Only a few extra variables are used.
*/

import java.util.Arrays;

public class LinearSearch {

    public static int search(int arr[], int x) {

        for(int i = 0; i < arr.length; i++) {

            if(x == arr[i]) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40};
        int x = 30;

        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("Element to search: " + x);

        int result = search(arr, x);

        System.out.println("Index: " + result);
    }
}