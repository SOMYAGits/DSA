/*
Problem: Perfect Sum Problem
Platform: GeeksforGeeks
Topic: Recursion
Pattern: Pick / Not Pick Recursion

Approach:
1. At each element, make two choices: pick or not pick.
2. Pick → subtract arr[idx] from the required sum.
3. Not Pick → keep the required sum unchanged.
4. At the end, if sum == 0, one valid subset is found.
5. If sum < 0 → return 0 because all elements are non-negative.

Example:
Input: arr = [2, 3, 5, 6, 8, 10], target = 10
Output: 3

Time Complexity: O(2^n)
Reason: Each element has two choices: pick or not pick.
{Not Acceptable for Gfg or leetcode, as it required from DP or Memoization}

Space Complexity: O(n)
Reason: Recursion stack can go up to n levels.
*/

public class PerfectSum {

    static int perfectSum(int[] arr, int target) {

        return subsetSum(arr, 0, target, arr.length);
    }

    static int subsetSum(int arr[], int idx, int sum, int n) {

        // All elements processed
        if(idx == n) {
            return sum == 0 ? 1 : 0;
        }

        // Required sum exceeded
        if(sum < 0) {
            return 0;
        }

        // Not Pick + Pick
        return subsetSum(arr, idx + 1, sum, n)
             + subsetSum(arr, idx + 1, sum - arr[idx], n);
    }

    public static void main(String[] args) {

        int[] arr = {2, 3, 5, 6, 8, 10};
        int target = 10;

        System.out.print("Array: ");

        for(int x : arr) {
            System.out.print(x + " ");
        }

        System.out.println();

        System.out.println("Target Sum: " + target);

        int result = perfectSum(arr, target);

        System.out.println("Number of Perfect Subsets: " + result);
    }
}