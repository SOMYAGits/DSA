/*
Problem: Multiplication Without Using * Operator
Platform: DSA Practice
Topic: Recursion
Pattern: Recursion + Repeated Addition

Approach:
Multiply two numbers using repeated addition.
Instead of using m * n, add m to itself n times.

Base Case:
If either number is 0, return 0.

Time Complexity: O(n)
Space Complexity: O(n)
*/

public class Multiplication_NoStar {
    public static void main(String[] args) {

        int num1 =5;
        int num2 =2;

        System.out.println("The Product of num1 and num2 without * is:");
        System.out.println(product(num1,num2));
    }
    static int product(int m,int n){
        if(m==0 || n==0)
              return 0;

        return m+product(m,n-1);
    }
}
