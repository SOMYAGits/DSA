/*
Problem: Minimum Add to Make Parentheses Valid
Platform: LeetCode
Topic: Stack, Strings
Pattern: Stack / Parentheses Matching

Approach:
Use a Stack to store unmatched opening brackets.
For every closing bracket:
- If an opening bracket is available, pop it.
- Otherwise, the closing bracket is unmatched, so increase count.

At the end, remaining elements in the stack are unmatched
opening brackets.

Answer = unmatched opening brackets + unmatched closing brackets.

Example:
Input:  "()))(("
Output: 4

Explanation:
There are 2 unmatched closing brackets and
2 unmatched opening brackets.
Answer = 2 + 2 = 4.

Time Complexity: O(n)
Reason: Each character is processed once.

Space Complexity: O(n)
Reason: In the worst case, all characters can be opening brackets
and stored in the stack.
*/

import java.util.Stack;

public class MinAddToMakeValid {

    public static int minAddToMakeValid(String s) {

        Stack<Character> stack = new Stack<>();
        int count = 0;

        for(char ch : s.toCharArray()) {

            if(ch == '(') {

                // Store opening bracket
                stack.push(ch);
            }

            else {

                // Match with opening bracket
                if(!stack.isEmpty()) {
                    stack.pop();
                }

                // No opening bracket to match
                else {
                    count++;
                }
            }
        }

        // Remaining opening brackets + unmatched closing brackets
        return stack.size() + count;
    }

    public static void main(String[] args) {

        String s = "()))((";

        System.out.println("Input: " + s);

        int result = minAddToMakeValid(s);

        System.out.println("Minimum additions required: " + result);
    }
}