/*
Problem: Insert * Between Adjacent Duplicate Characters
Platform: DSA Practice
Topic: Recursion
Pattern: Recursion + String Processing

Approach:
Check the first two characters of the string.
If both characters are the same, insert '*' between them.
Then recursively process the remaining string.

Example:
Input:  "hello"
Output: "hel*lo"

Base Case:
If the string contains 0 or 1 character, return the string as it is.

Time Complexity: O(n²)
Space Complexity: O(n²)
*/

public class PairStar {
    static String insertStar(String str){
        if(str.length()<=1)
            return str;

        if(str.charAt(0)==str.charAt(1))
            return str.charAt(0)+"*"+insertStar(str.substring(1));

        return str.charAt(0)+insertStar(str.substring(1));
    }

    public static void main(String[] args) {
        System.out.println(insertStar("Hello"));
    }
}
