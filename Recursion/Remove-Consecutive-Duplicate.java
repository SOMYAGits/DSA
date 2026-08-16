/*
Problem: Remove Consecutive Duplicates
Platform: Coding Ninjas / CodeStudio
Topic: Recursion, Strings
Pattern: Recursion + String Traversal

Approach:
Compare the first two characters.
If they are same, remove the first character and recurse.
Otherwise, keep the first character and recurse on the remaining string.

Example:
Input:  aabccba
Output: abcba

Base Case:
If string length <= 1, return the string.

Time Complexity: O(n²)
Reason: substring() creates a new string in each recursive call,
so characters are copied repeatedly.

Space Complexity: O(n²)
Reason: Recursive call stack uses O(n) space and substring()
creates additional strings across the recursive calls.
*/

public class RemoveConsecutiveDuplicates {

    static String removeConsecutiveDuplicates(String s) {

        if(s.length() <= 1) {
            return s;
        }

        if(s.charAt(0) == s.charAt(1)) {
            return removeConsecutiveDuplicates(s.substring(1));
        }

        return s.charAt(0) + removeConsecutiveDuplicates(s.substring(1));
    }

    public static void main(String[] args) {

        String str = "aabccba";

        System.out.println("Original String: " + str);

        String result = removeConsecutiveDuplicates(str);

        System.out.println("After Removing Consecutive Duplicates: " + result);
    }
}