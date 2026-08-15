/*
Problem: Print Numbers in Increasing Order
Platform: DSA Practice
Topic: Recursion
Pattern: Recursion + Backtracking

Approach:
First call the function for n-1.
Print n after the recursive call returns.
This prints numbers from 1 to n in increasing order.

Example:
Input:  5
Output: 1 2 3 4 5

Base Case:
If n == 0, return.

Time Complexity: O(n)
Reason: The function is called n times.

Space Complexity: O(n)
Reason: n recursive calls are stored in the call stack.
*/

    public class PrintINcrementSeries {
        
        static void printIncr(int n){
            if(n==0)
                return;

            printIncr(n-1);
            System.out.print(n+" ");

        }
        public static void main(String[] args) {
            int num=5;
            System.out.println("The Incrementing Version of Number "+num);
            printIncr(num);
        }
    }
