/*
Problem: Remove K Digits
Platform: LeetCode
Topic: Stack
Pattern: Monotonic Increasing Stack

Approach:
Remove larger digits from the stack when a smaller digit appears.
After traversal, remove remaining digits from the end if needed.
Remove leading zeroes and return "0" if the result is empty.

Example:
Input:  num = "1432219", k = 3
Output: "1219"

Time Complexity: O(n)
Reason: Each digit is pushed and popped at most once.

Space Complexity: O(n)
Reason: Stack and StringBuilder can store O(n) digits.
*/

import java.util.Stack;

public class RemoveKDigits {

    public static String removeKdigits(String num, int k) {

        Stack<Character> st = new Stack<>();

        for(char ch : num.toCharArray()) {

            // Remove larger digits
            while(k > 0 && !st.isEmpty() && st.peek() > ch) {
                st.pop();
                k--;
            }

            st.push(ch);
        }

        // Remove remaining digits from the end
        while(k > 0 && !st.isEmpty()) {
            st.pop();
            k--;
        }

        StringBuilder sb = new StringBuilder();

        // Build result
        for(char ch : st) {
            sb.append(ch);
        }

        // Remove leading zeroes
        while(sb.length() != 0 && sb.charAt(0) == '0') {
            sb.deleteCharAt(0);
        }

        return sb.length() == 0 ? "0" : sb.toString();
    }

    public static void main(String[] args) {

        String num = "1432219";
        int k = 3;

        System.out.println("Number: " + num);
        System.out.println("Digits to Remove: " + k);

        String result = removeKdigits(num, k);

        System.out.println("Smallest Number: " + result);
    }
}