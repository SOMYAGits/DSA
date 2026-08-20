/*
Problem: Valid Parentheses
Platform: LeetCode
Topic: Stack, Strings
Pattern: Parenthesis Validation

Approach:
Use a Stack to store opening brackets.
For every closing bracket, check whether it matches
the top opening bracket.
If it does not match, return false.
At the end, the stack must be empty.

Example:
Input:  "{[()]}"
Output: true

Input:  "{[(])}"
Output: false

Time Complexity: O(n)
Reason: Each character is pushed and popped at most once.

Space Complexity: O(n)
Reason: In the worst case, all opening brackets are
stored in the stack.
*/

import java.util.Stack;

public class ValidParentheses {

    public static boolean isValid(String s) {

        Stack<Character> stack = new Stack<>();

        char[] str = s.toCharArray();

        for(char ch : str) {

            // Push opening brackets
            if(ch == '(' || ch == '{' || ch == '[') {

                stack.push(ch);
            }

            else {

                // Closing bracket without an opening bracket
                if(stack.isEmpty()) {
                    return false;
                }

                // Get the top opening bracket
                char top = stack.pop();

                // Check whether brackets match
                if((ch == ')' && top != '(') ||
                   (ch == '}' && top != '{') ||
                   (ch == ']' && top != '[')) {

                    return false;
                }
            }
        }

        // All brackets must be matched
        return stack.isEmpty();
    }

    public static void main(String[] args) {

        String s = "{[()]}";

        System.out.println("Input: " + s);

        boolean result = isValid(s);

        System.out.println("Valid Parentheses: " + result);
    }
}