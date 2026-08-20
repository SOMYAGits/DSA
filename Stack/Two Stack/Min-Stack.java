/*
Problem: Min Stack
Platform: LeetCode
Topic: Stack
Pattern: Two Stack 

Approach:
Use two stacks:
1. stack -> stores all elements.
2. minStack -> stores the minimum elements.

When pushing:
- Push the value into stack.
- If minStack is empty or the new value is <= current minimum,
  push it into minStack too.

When popping:
- If the top of stack is equal to the top of minStack,
  remove it from minStack.
- Then remove it from stack.

getMin() gives the current minimum in O(1) time.

Example:
push(5)
push(3)
push(7)
push(2)

Stack:    [5, 3, 7, 2]
MinStack: [5, 3, 2]

getMin() -> 2

After pop():
Stack:    [5, 3, 7]
MinStack: [5, 3]

getMin() -> 3

Time Complexity:
push()   -> O(1)
pop()    -> O(1)
top()    -> O(1)
getMin() -> O(1)

Space Complexity: O(n)
Reason: Two stacks are used to store the elements.
*/

import java.util.Stack;

public class MinStack {

    private Stack<Integer> stack;
    private Stack<Integer> minStack;

    // Constructor
    public MinStack() {

        stack = new Stack<>();
        minStack = new Stack<>();
    }

    // Add element
    public void push(int value) {

        stack.push(value);

        // Store value if it is the new minimum
        if(minStack.isEmpty() || value <= minStack.peek()) {
            minStack.push(value);
        }
    }

    // Remove top element
    public void pop() {

        // Remove from minStack if it is the current minimum
        if(stack.peek().equals(minStack.peek())) {
            minStack.pop();
        }

        stack.pop();
    }

    // Return top element
    public int top() {

        return stack.peek();
    }

    // Return minimum element
    public int getMin() {

        return minStack.peek();
    }

    public static void main(String[] args) {

        MinStack minStack = new MinStack();

        // Push elements
        minStack.push(5);
        minStack.push(3);
        minStack.push(7);
        minStack.push(2);

        System.out.println("Current Top: "
                + minStack.top());

        System.out.println("Current Minimum: "
                + minStack.getMin());

        // Remove 2
        minStack.pop();

        System.out.println("After Pop:");
        System.out.println("Current Top: "
                + minStack.top());

        System.out.println("Current Minimum: "
                + minStack.getMin());
    }
}