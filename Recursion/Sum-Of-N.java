/*
Problem: Sum of N Natural Numbers
Platform: DSA Practice
Topic: Recursion
Pattern: Basic Recursion / Linear Recursion

Approach:
Calculate the sum recursively:
sum(n) = n + sum(n-1)
Base Case: n == 0

Time Complexity: O(n)
Space Complexity: O(n)
Reason: There are n recursive calls, and each call is stored in the call stack.
*/


public class SumNNaturalNum {
   public static void main(String[] args) {
        int num=10;
        System.out.println("The sum of 10 natural numbers:");
        int sumN=Sum(num);
        System.out.println(sumN);
    }


    static int Sum(int n) {
      if(n==0)
          return 0;

     int sum=n+Sum(n-1);
     return sum;

    }
}