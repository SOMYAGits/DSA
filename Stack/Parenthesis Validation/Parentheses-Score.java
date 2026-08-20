/*
Problem: Score of Parentheses
Platform: LeetCode
Topic: Stack, Strings
Pattern: Parentheses Validation

Approach:
Use a Stack to store the score at each level of parentheses.
Push 0 when '(' is found.

When ')' is found:
- Pop the score inside the current pair.
- Calculate its score:
    ()   -> 1
    (A)  -> 2 * score(A)
- Add this score to the previous level.

Example:
Input:  "(()(()))"
Output: 6

Scoring Rules:
() = 1
AB = A + B
(A) = 2 * A

Time Complexity: O(n)
Reason: Each character is processed once.

Space Complexity: O(n)
Reason: The stack can contain up to n/2 nested levels.
*/

import java.util.Stack;

public class ScoreOfParentheses {

    public static int scoreOfParentheses(String s) {

        Stack<Integer> stack = new Stack<>();

        // Score of the outermost level
        stack.push(0);

        for(char ch : s.toCharArray()) {

            if(ch == '(') {

                // Start a new nested level
                stack.push(0);
            }

            else {

                // Get score inside current parentheses
                int top = stack.pop();

                // () = 1
                // (A) = 2 * A
                int score = Math.max(2 * top, 1);

                // Add current score to previous level
                stack.push(stack.pop() + score);
            }
        }

        return stack.pop();
    }

    public static void main(String[] args) {

        String s = "(()(()))";

        System.out.println("Input: " + s);

        int result = scoreOfParentheses(s);

        System.out.println("Score of Parentheses: " + result);
    }
}