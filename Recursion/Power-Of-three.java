/*
Problem: Check if a Number is a Power of 3
Platform: DSA Practice
Topic: Recursion
Pattern: Recursive Division

Approach:
Divide the number by 3 recursively.
If n becomes 1, it is a power of 3.
If n <= 0 or n is not divisible by 3, return false.

Example:
Input:  27
Output: true

Input:  28
Output: false

Base Case:
If n == 1, return true.

Time Complexity: O(log₃ n)
Reason: The number is divided by 3 in every recursive call.

Space Complexity: O(log₃ n)
Reason: Each recursive call is stored in the call stack.
*/

public class PowerOfThree {
    static boolean isPowerOfThree(int n){
        if(n==1)
            return true;

        if(n<=0 || n%3!=0)
             return false;

        return isPowerOfThree(n/3);
    }

    public static void main(String[] args) {
        int num=27;
        System.out.println(isPowerOfThree(num));
    }
}