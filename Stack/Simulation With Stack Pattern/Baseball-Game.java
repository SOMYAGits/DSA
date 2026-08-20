/*
Problem: Baseball Game
Platform: LeetCode
Topic: Stack
Pattern: Simulation with Stack Pattern

Approach:
Use a stack to store valid scores.
C removes the last score, D doubles it,
+ adds the last two scores, otherwise push the number.

Example:
Input: ["5","2","C","D","+"]
Output: 30

Time Complexity: O(n)
Reason: Each operation is processed once.

Space Complexity: O(n)
Reason: Stack can store up to n scores.
*/

import java.util.Stack;

public class BaseballGame {

    public static int calPoints(String[] operations) {

        Stack<Integer> myStack = new Stack<>();

        for(String op : operations) {

            if(op.equals("C")) {

                // Remove last score
                myStack.pop();
            }

            else if(op.equals("D")) {

                // Double last score
                int product = myStack.peek() * 2;
                myStack.push(product);
            }

            else if(op.equals("+")) {

                // Add last two scores
                int first = myStack.pop();
                int second = myStack.peek();

                myStack.push(first);
                myStack.push(first + second);
            }

            else {

                // Add new score
                myStack.push(Integer.parseInt(op));
            }
        }

        int sum = 0;

        // Calculate total score
        for(int rec : myStack) {
            sum += rec;
        }

        return sum;
    }

    public static void main(String[] args) {

        String[] operations = {"5", "2", "C", "D", "+"};

        System.out.print("Operations: ");

        for(String op : operations) {
            System.out.print(op + " ");
        }

        System.out.println();

        int result = calPoints(operations);

        System.out.println("Total Score: " + result);
    }
}