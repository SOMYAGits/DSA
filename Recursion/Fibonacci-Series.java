/*
Problem: Fibonacci Number
Platform: LeetCode
Topic: Recursion
Pattern: Recursion

Approach:
For n = 0 or n = 1, return n.
Otherwise, calculate the current Fibonacci number
using the previous two Fibonacci numbers.

Example:
Input:  5
Output: 5

Fibonacci Series:
0 1 1 2 3 5

Base Case:
If n <= 1, return n.

Time Complexity: O(2^n)
Reason: Each call creates two more recursive calls,
so the number of calls grows exponentially.

Space Complexity: O(n)
Reason: The maximum depth of the recursive call stack is n.
*/

public class Fibonacci {

    public static int fib(int n) {

        // Base case
        if(n <= 1)
            return n;

        // Recursive calls
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {

        int n = 5;

        System.out.println("Fibonacci number at position "
                + n + ":");

        System.out.println(fib(n));
    }
}