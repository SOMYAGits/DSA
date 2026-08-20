/*
Problem: Design Browser History
Platform: LeetCode
Topic: Stack
Pattern: Two Stacks / Simulation

Approach:
Use two stacks:
1. backStack    -> stores previously visited pages.
2. forwardStack -> stores pages available for forward navigation.

visit(url):
- Push current page into backStack.
- Make url the current page.
- Clear forwardStack because visiting a new page removes
  the forward history.

back(steps):
- Move current page to forwardStack.
- Get previous page from backStack.
- Repeat until steps are completed or backStack is empty.

forward(steps):
- Move current page to backStack.
- Get next page from forwardStack.
- Repeat until steps are completed or forwardStack is empty.

Example:
Homepage: "google.com"

visit("youtube.com")
visit("github.com")

back(1) -> "youtube.com"
forward(1) -> "github.com"

Time Complexity:
visit() -> O(1)
back() -> O(steps)
forward() -> O(steps)

Space Complexity: O(n)
Reason: The two stacks store the browser history.
*/

import java.util.Stack;

public class BrowserHistory {

    private Stack<String> backStack;
    private Stack<String> forwardStack;
    private String current;

    // Constructor
    public BrowserHistory(String homepage) {

        backStack = new Stack<>();
        forwardStack = new Stack<>();
        current = homepage;
    }

    // Visit a new URL
    public void visit(String url) {

        // Save current page before visiting new page
        backStack.push(current);

        current = url;

        // Forward history is removed
        forwardStack.clear();
    }

    // Go back by given steps
    public String back(int steps) {

        while(steps > 0 && !backStack.isEmpty()) {

            // Save current page for forward navigation
            forwardStack.push(current);

            // Move to previous page
            current = backStack.pop();

            steps--;
        }

        return current;
    }

    // Go forward by given steps
    public String forward(int steps) {

        while(steps > 0 && !forwardStack.isEmpty()) {

            // Save current page for back navigation
            backStack.push(current);

            // Move to next page
            current = forwardStack.pop();

            steps--;
        }

        return current;
    }

    public static void main(String[] args) {

        BrowserHistory browser = new BrowserHistory("google.com");

        // Visit pages
        browser.visit("youtube.com");
        browser.visit("github.com");

        System.out.println("Current Page: github.com");

        // Go back
        System.out.println("After back(1): "
                + browser.back(1));

        // Go forward
        System.out.println("After forward(1): "
                + browser.forward(1));

        // Visit another page
        browser.visit("leetcode.com");

        System.out.println("After visiting leetcode.com: "
                + browser.current);

        // Try to go forward
        System.out.println("After forward(1): "
                + browser.forward(1));
    }
}