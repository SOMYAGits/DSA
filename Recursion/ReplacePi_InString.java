/*
Problem: Replace "pi" with "3.14" in a String
Platform: DSA Practice
Topic: Recursion
Pattern: String Recursion

Approach:
Check the first 2 characters.
If they are "pi", replace them with "3.14".
Otherwise, keep the first character and move ahead.

Example:
Input:  "pipi"
Output: "3.143.14"

Base Case:
If length <= 1, return the string.

Time Complexity: O(n²)
Reason: substring() creates a new string at each recursive call.

Space Complexity: O(n²)
Reason: O(n) recursion calls + new substring strings.
*/

public class ReplacePi_InString {
    static String replacePi(String str){
        if(str.length()<=1)
              return str;

        if(str.charAt(0)=='p' && str.charAt(1)=='i'){
            return "3.14"+replacePi(str.substring(2));
        }
        else{
            return str.charAt(0)+replacePi(str.substring(1));
        }
    }
    public static void main(String[] args) {
        String org="piabpi";
        
        output=replacePi(org);
        System.out.println(output);
    }
}
