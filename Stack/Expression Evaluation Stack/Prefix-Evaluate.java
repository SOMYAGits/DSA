/*
Problem: Evaluate Prefix Expression
Platform: GeeksforGeeks
Topic: Stack
Pattern: Expression Evaluation Stack

Approach:
Traverse the expression from right to left.
Push numbers into the stack.
For an operator, pop two operands, perform the operation,
and push the result back.

Example:
Input:  ["+","*","2","3","4"]
Output: 10

Time Complexity: O(n)
Reason: Each token is processed once.

Space Complexity: O(n)
Reason: Stack can store up to n values.
*/

import java.util.Stack;

public class EvaluatePrefix {

    public static int evaluatePrefix(String[] arr) {

        Stack<Integer> st = new Stack<>();

        int n = arr.length;

        // Traverse from right to left
        for(int i = n - 1; i >= 0; i--) {

            String str = arr[i];

            int a, b;

            switch(str) {

                case "+":

                    a = st.pop();
                    b = st.pop();

                    st.push(a + b);
                    break;

                case "-":

                    a = st.pop();
                    b = st.pop();

                    st.push(a - b);
                    break;

                case "*":

                    a = st.pop();
                    b = st.pop();

                    st.push(a * b);
                    break;

                case "/":

                    a = st.pop();
                    b = st.pop();

                    // Integer division
                    st.push(a / b);
                    break;

                case "^":

                    a = st.pop();
                    b = st.pop();

                    st.push((int)Math.pow(a, b));
                    break;

                default:

                    // Push number
                    st.push(Integer.parseInt(str));
            }
        }

        return st.pop();
    }

    public static void main(String[] args) {

        String[] arr = {"+", "*", "2", "3", "4"};

        int result = evaluatePrefix(arr);

        System.out.println("Prefix Expression Result: " + result);
    }
}