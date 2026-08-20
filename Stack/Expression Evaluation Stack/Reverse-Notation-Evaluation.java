/*
Problem: Evaluate Reverse Polish Notation
Platform: LeetCode
Topic: Stack
Pattern: Expression Evaluation Stack

Approach:
Push numbers into the stack.
For an operator, pop the last two numbers, perform
the operation, and push the result back.

Example:
Input:  ["2","1","+","3","*"]
Output: 9

Time Complexity: O(n)
Reason: Each token is processed once.

Space Complexity: O(n)
Reason: Stack can store up to n values.
*/

import java.util.Stack;

public class EvaluateRPN {

    public static int evalRPN(String[] tokens) {

        Stack<Integer> st = new Stack<>();

        for(String str : tokens) {

            int a, b;

            switch(str) {

                case "+":

                    b = st.pop();
                    a = st.pop();

                    st.push(a + b);
                    break;

                case "-":

                    b = st.pop();
                    a = st.pop();

                    st.push(a - b);
                    break;

                case "*":

                    b = st.pop();
                    a = st.pop();

                    st.push(a * b);
                    break;

                case "/":

                    b = st.pop();
                    a = st.pop();

                    // Java division truncates toward zero
                    st.push(a / b);
                    break;

                case "^":

                    b = st.pop();
                    a = st.pop();

                    st.push((int)Math.pow(a, b));
                    break;

                default:

                    // Push number into stack
                    st.push(Integer.parseInt(str));
            }
        }

        return st.pop();
    }

    public static void main(String[] args) {

        String[] tokens = {"2", "1", "+", "3", "*"};

        int result = evalRPN(tokens);

        System.out.println("Result: " + result);
    }
}