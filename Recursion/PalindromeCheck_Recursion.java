/*
Problem: Check if a String is Palindrome
Platform: DSA Practice
Topic: Recursion
Pattern: Recursion + Two Pointers (First & Last Character)

Approach:
Compare the first and last characters of the string.
If they are different, return false.
If they are the same, recursively check the remaining substring.
Base Case: If the string has 0 or 1 character, return true.

Time Complexity: O(n²)
Space Complexity: O(n²)
*/

public class PalindromeCheck_Recursion {
    static boolean isPalindrome(String str) {
        if (str.length() <= 1)
            return true;

        if (str.charAt(0) != str.charAt(str.length() - 1))
            return false;

        return isPalindrome(str.substring(1, str.length() - 1));
    }
    public static void main(String[] args) {
        System.out.println(isPalindrome("malayalam"));
    }

}























































