/*
Problem: Removing Stars From a String
Platform: LeetCode
Topic: Stack
Pattern: Simulation with Stack Pattern

Approach:
Push normal characters into the stack.
When '*' appears, remove the previous character using pop().
Finally, build the result from the stack.

Example:
Input:  "leet**cod*e"
Output: "lecoe"

Time Complexity: O(n)
Reason: Each character is processed once.

Space Complexity: O(n)
Reason: Stack and StringBuilder use O(n) space.
*/

import java.util.Stack;

public class RemoveStars {

    public static String removeStars(String s) {

        Stack<Character> stack = new Stack<>();

        for(char ch : s.toCharArray()) {

            if(ch == '*') {

                // Remove previous character
                stack.pop();
            }
            else {

                // Store normal character
                stack.push(ch);
            }
        }

        StringBuilder sb = new StringBuilder();

        // Build final string
        for(char ch : stack) {
            sb.append(ch);
        }

        return sb.toString();
    }

    public static void main(String[] args) {

        String s = "leet**cod*e";

        System.out.println("Input: " + s);

        String result = removeStars(s);

        System.out.println("After Removing Stars: " + result);
    }
}