/*
Problem: Remove Outermost Parentheses
Platform: LeetCode
Topic: Stack, Strings
Pattern: Parentheses Validation

Approach:
Use a Stack to track the depth of parentheses.
For an opening '(':
- If the stack is not empty, it is not an outermost bracket,
  so add it to the result.
- Push '(' into the stack.

For a closing ')':
- Pop the matching '('.
- If the stack is not empty after popping, add ')' to the result.
  Otherwise, it was an outermost bracket.

Example:
Input:  "(()())(())"
Output: "()()()"

Time Complexity: O(n)
Reason: Each character is processed once.

Space Complexity: O(n)
Reason: The stack can contain up to n/2 opening brackets.
*/

import java.util.Stack;

public class RemoveOuterParentheses {

    public static String removeOuterParentheses(String s) {

        Stack<Character> stack = new Stack<>();
        StringBuilder sb = new StringBuilder();

        char[] sArr = s.toCharArray();

        for(char ch : sArr) {

            if(ch == '(') {

                // Add only non-outermost '('
                if(!stack.isEmpty()) {
                    sb.append(ch);
                }

                stack.push(ch);
            }

            else {

                // Remove matching '('
                stack.pop();

                // Add only non-outermost ')'
                if(!stack.isEmpty()) {
                    sb.append(ch);
                }
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {

        String s = "(()())(())";

        System.out.println("Original String: " + s);

        String result = removeOuterParentheses(s);

        System.out.println("After Removing Outer Parentheses: " + result);
    }
}