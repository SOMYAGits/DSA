/*
Problem: Goal Parser Interpretation
Platform: LeetCode
Topic: Stack
Pattern: String Parsing Pattern

Approach:
Traverse the command string.
G → append "G".
() → append "o".
(al) → append "al".

Example:
Input:  "G()(al)"
Output: "Goal"

Time Complexity: O(n)
Reason: Each character is visited once.

Space Complexity: O(n)
Reason: StringBuilder stores the result.
*/

public class GoalParserInterpretation {

    public static String interpret(String command) {

        StringBuilder sb = new StringBuilder();

        int n = command.length();

        for(int i = 0; i < n; i++) {

            if(command.charAt(i) == 'G') {

                sb.append("G");
            }

            else if(command.charAt(i) == ')') {

                if(command.charAt(i - 1) == '(') {

                    // () -> o
                    sb.append("o");
                }
                else {

                    // (al) -> al
                    sb.append("al");
                }
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {

        String command = "G()(al)";

        System.out.println("Input: " + command);

        String result = interpret(command);

        System.out.println("Output: " + result);
    }
}