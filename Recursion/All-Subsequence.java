/*
Problem: All Subsequences Of a String
Platform: GeeksforGeeks
Topic: Recursion
Pattern: Pick / Not Pick Recursion

Approach:
1. At each character, make two choices: pick or not pick.
2. Not Pick → move to the next character without adding it.
3. Pick → add the character to current and move ahead.
4. When all characters are processed, add current to result.
5. Sort the result before returning.

Example:
Input: s = "abc"
Output: ["", "a", "ab", "abc", "ac", "b", "bc", "c"]

Time Complexity: O(2^n × n)
Reason: 2^n subsets are generated and strings may take O(n) to create/store.

Space Complexity: O(2^n × n)
Reason: Result stores 2^n subsets, each up to n characters.
*/

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PowerSet {

    public static List<String> powerSet(String s) {

        List<String> result = new ArrayList<>();

        generate(s, 0, "", result);

        // Sort subsets lexicographically
        Collections.sort(result);

        return result;
    }

    public static void generate(String str, int idx,
                                String current, List<String> result) {

        // All characters processed
        if(idx == str.length()) {
            result.add(current);
            return;
        }

        // Not Pick current character
        generate(str, idx + 1, current, result);

        // Pick current character
        generate(str, idx + 1,
                 current + str.charAt(idx), result);
    }

    public static void main(String[] args) {

        String s = "abc";

        List<String> result = powerSet(s);

        System.out.println("String: " + s);
        System.out.println("Power Set: " + result);
    }
}