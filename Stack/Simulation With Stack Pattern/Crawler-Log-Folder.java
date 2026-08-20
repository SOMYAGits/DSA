/*
Problem: Crawler Log Folder
Platform: LeetCode
Topic: Stack
Pattern: Simulation with Stack Pattern

Approach:
Use a stack to store the current folder path.
"../" moves back by popping a folder.
"./" stays in the current folder.
Other folder names are pushed into the stack.
Stack size gives the minimum operations to return to main folder.

Example:
Input:  ["d1/","d2/","../","d21/","./"]
Output: 2

Time Complexity: O(n)
Reason: Each log is processed once.

Space Complexity: O(n)
Reason: Stack can store up to n folders.
*/

import java.util.Stack;

public class CrawlerLogFolder {

    public static int minOperations(String[] logs) {

        Stack<String> stack = new Stack<>();

        for(String log : logs) {

            if(log.equals("../")) {

                // Move to parent folder
                if(!stack.isEmpty()) {
                    stack.pop();
                }
            }

            else if(!log.equals("./")) {

                // Enter new folder
                stack.push(log);
            }
        }

        // Number of folders from main directory
        return stack.size();
    }

    public static void main(String[] args) {

        String[] logs = {"d1/", "d2/", "../", "d21/", "./"};

        System.out.print("Logs: ");

        for(String log : logs) {
            System.out.print(log + " ");
        }

        System.out.println();

        int result = minOperations(logs);

        System.out.println("Minimum Operations: " + result);
    }
}