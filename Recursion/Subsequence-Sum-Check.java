/*
Problem: Check Subsequence Sum
Platform: GeeksforGeeks
Topic: Recursion
Pattern: Pick / Not Pick Recursion

Approach:
1. If sum == k → target found, return true.
2. If sum > k → return false because adding more will exceed k.
3. If sum < k → continue recursion by picking or skipping the element.
4. Pick → add arr[i] to sum.
5. Not Pick → keep sum unchanged.

Example:
Input: arr = [1, 2, 3, 4], k = 5
Output: true

Time Complexity: O(2^n)
Reason: Each element has two choices: pick or not pick.

Space Complexity: O(n)
Reason: Recursion stack can go up to n levels.
*/

public class CheckSubsequenceSum {

    public static boolean checkSubsequenceSum(int[] arr, int k) {
        return check(0, 0, arr, k);
    }

    public static boolean check(int i, int sum, int[] arr, int k) {

        // Target sum found
        if(sum == k) {
            return true;
        }

        // Sum exceeded target or array ended
        if(i == arr.length || sum > k) {
            return false;
        }

        // Pick current element OR skip current element
        return check(i + 1, sum + arr[i], arr, k)
                || check(i + 1, sum, arr, k);
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4};
        int k = 5;

        System.out.print("Array: ");

        for(int x : arr) {
            System.out.print(x + " ");
        }

        System.out.println();

        System.out.println("Target Sum: " + k);

        boolean result = checkSubsequenceSum(arr, k);

        System.out.println("Subsequence Exists: " + result);
    }
}