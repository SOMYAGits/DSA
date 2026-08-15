/*
Problem: Sum of Digits
Platform: GFG
Topic: Recursion
Pattern: Recursion + Digit Processing

Approach:
Take the last digit using n % 10.
Add it to the sum of remaining digits.
Remove the last digit using n / 10.

Example:
Input:  1234
Output: 10

Base Case:
If n <= 9, return n.

Time Complexity: O(log₁₀ n)
Reason: One digit is removed in every recursive call.

Space Complexity: O(log₁₀ n)
Reason: Recursive calls are stored in the call stack.
*/

public class SumOfDigits {

    static int sumOfDigits(int n) {

        if(n <= 9)
            return n;

        int rem = n % 10;

        return rem + sumOfDigits(n / 10);
    }

    public static void main(String[] args) {

        int num = 1234;

        System.out.println("Sum of digits of " + num + ":");
        System.out.println(sumOfDigits(num));
    }
}