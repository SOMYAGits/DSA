/*
Problem: Backspace String Compare
Platform: LeetCode
Topic: Stack, Strings
Pattern: Two Stack 

Approach:
Use one Stack for each string.
For a normal character, push it into the stack.
For '#', remove the last character if the stack is not empty.
After processing both strings, compare the two stacks.

Example:
Input:  s = "ab#c", t = "ad#c"
Output: true

Explanation:
"ab#c" -> "ac"
"ad#c" -> "ac"
Both strings are equal.

Time Complexity: O(n + m)
Reason: Each character of both strings is processed once.

Space Complexity: O(n + m)
Reason: Stacks store the remaining characters of both strings.
*/

import java.util.Stack;

public class BackspaceStringCompare {

    public static boolean backspaceCompare(String s, String t) {

        Stack<Character> s1 = new Stack<>();
        Stack<Character> t1 = new Stack<>();

        // Process first string
        for(char ch1 : s.toCharArray()) {

            if(ch1 == '#') {

                // Remove previous character
                if(!s1.isEmpty()) {
                    s1.pop();
                }
            }
            else {

                // Store normal character
                s1.push(ch1);
            }
        }

        // Process second string
        for(char ch2 : t.toCharArray()) {

            if(ch2 == '#') {

                // Remove previous character
                if(!t1.isEmpty()) {
                    t1.pop();
                }
            }
            else {

                // Store normal character
                t1.push(ch2);
            }
        }

        // Compare final strings
        return s1.equals(t1);
    }

    public static void main(String[] args) {

        String s = "ab#c";
        String t = "ad#c";

        System.out.println("String 1: " + s);
        System.out.println("String 2: " + t);

        boolean result = backspaceCompare(s, t);

        System.out.println("Are both strings equal? " + result);
    }
}