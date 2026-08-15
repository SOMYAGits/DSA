/*
Problem: Count Zeroes in a Number
Platform: DSA Practice
Topic: Recursion
Pattern: Recursion + Digit Processing

Approach:
Check the last digit using num % 10.
If the last digit is 0, increase the count.
Remove the last digit using num / 10.
Repeat recursively until the number becomes 0.

Example:
Input:  1080
Output: 2

Base Case:
If num == 0, return 1.

Time Complexity: O(log₁₀ n)
Reason: One digit is removed in every recursive call.

Space Complexity: O(log₁₀ n)
Reason: Recursive calls are stored in the call stack.
*/

public class CountZeroes {
    static int zeroCount(int num){
        int x=0;
        if(num==0)
            return 1;

        if(num>=1 && num<=9)
            return 0;

        if(num%10==0)
            x=1;

        return x+zeroCount(num/10);
    }

    public static void main(String[] args) {
        System.out.println("The Count of 0's in given number are:");
        System.out.println(zeroCount(1080));
    }
}
