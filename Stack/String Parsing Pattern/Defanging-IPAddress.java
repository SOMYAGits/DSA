/*
Problem: Defanging an IP Address
Platform: LeetCode
Topic: Stack
Pattern: String Parsing Pattern

Approach:
Traverse the string and replace every '.' with "[.]".
Append other characters as they are.

Example:
Input:  "1.1.1.1"
Output: "1[.]1[.]1[.]1"

Time Complexity: O(n)
Reason: Each character is processed once.

Space Complexity: O(n)
Reason: StringBuilder stores the result.
*/

public class DefangIPAddr {

    public static String defangIPaddr(String address) {

        StringBuilder sb = new StringBuilder();

        int n = address.length();

        for(int i = 0; i < n; i++) {

            if(address.charAt(i) == '.') {

                // Replace . with [.]
                sb.append("[.]");
            }
            else {

                // Append normal character
                sb.append(address.charAt(i));
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {

        String address = "1.1.1.1";

        System.out.println("Original IP: " + address);

        String result = defangIPaddr(address);

        System.out.println("Defanged IP: " + result);
    }
}