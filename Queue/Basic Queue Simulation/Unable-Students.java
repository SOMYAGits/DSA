/*
Problem: Number of Students Unable to Eat Lunch
Platform: LeetCode
Topic: Queue
Pattern: Basic Queue Simulation

Approach:
Store students in a queue.
If the front student wants the current sandwich, remove both.
Otherwise, move the student to the back.
Stop when students keep rotating without getting a sandwich.

Example:
Input: students = [1,1,0,0], sandwiches = [0,1,0,1]
Output: 0

Time Complexity: O(n²)
Reason: A student may move through the queue many times.

Space Complexity: O(n)
Reason: Queue stores all students.
*/

import java.util.Queue;
import java.util.LinkedList;

public class CountStudents {

    public static int countStudents(int[] students, int[] sandwiches) {

        Queue<Integer> stud = new LinkedList<>();
        int count = 0;

        // Add students to queue
        for(int student : students) {
            stud.offer(student);
        }

        int i = 0;

        // Simulate sandwich distribution
        while(i < sandwiches.length && count < stud.size()) {

            if(stud.peek() == sandwiches[i]) {

                // Student gets sandwich
                stud.poll();
                i++;
                count = 0;
            }
            else {

                // Move student to the back
                stud.offer(stud.poll());
                count++;
            }
        }

        // Students unable to eat
        return stud.size();
    }

    public static void main(String[] args) {

        int[] students = {1, 1, 0, 0};
        int[] sandwiches = {0, 1, 0, 1};

        int result = countStudents(students, sandwiches);

        System.out.println("Students Unable to Eat: " + result);
    }
}