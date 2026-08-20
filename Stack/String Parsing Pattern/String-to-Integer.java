/*
Problem: String to Integer (atoi)
Platform: LeetCode
Topic: Stack
Pattern: String Parsing Pattern

Approach:
Skip leading spaces, check the sign, and process digits.
Build the number while checking integer overflow.
Return INT_MAX or INT_MIN if overflow occurs.

Example:
Input:  "   -42"
Output: -42

Time Complexity: O(n)
Reason: Each character is processed at most once.

Space Complexity: O(1)
Reason: Only a few variables are used.
*/

public class StringToInteger {

    public static int myAtoi(String s) {

        int n = s.length();
        int i = 0;

        // Skip leading spaces
        while(i < n && s.charAt(i) == ' ') {
            i++;
        }

        if(i == n) {
            return 0;
        }

        // Check sign
        int sign = 1;

        if(i < n && s.charAt(i) == '+') {
            i++;
        }
        else if(i < n && s.charAt(i) == '-') {
            sign = -1;
            i++;
        }

        long num = 0;

        // Process digits
        while(i < n && Character.isDigit(s.charAt(i))) {

            int digit = s.charAt(i) - '0';

            // Check integer overflow
            if(num > (Integer.MAX_VALUE - digit) / 10) {

                if(sign == 1) {
                    return Integer.MAX_VALUE;
                }
                else {
                    return Integer.MIN_VALUE;
                }
            }

            num = num * 10 + digit;
            i++;
        }

        num = num * sign;

        return (int) num;
    }

    public static void main(String[] args) {

        String s = "   -42";

        System.out.println("Input: " + s);

        int result = myAtoi(s);

        System.out.println("Output: " + result);
    }
}