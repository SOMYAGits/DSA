/*
Problem: Two Sum
Platform: LeetCode
Topic: Arrays
Pattern: HashMap / Hashing

Approach:
Store each number and its index in a HashMap.
For every element, calculate its complement:
complement = target - current element.
If the complement is already in the map, return both indices.
Otherwise, store the current element and its index.

Example:
Input:  nums = [2, 7, 11, 15], target = 9
Output: [0, 1]

Time Complexity: O(n)
Reason: Each element is visited once and HashMap operations
take O(1) average time.

Space Complexity: O(n)
Reason: HashMap can store up to n elements.
*/

import java.util.HashMap;
import java.util.Arrays;

public class TwoSum {

    public static int[] twoSum(int[] nums, int target) {

        int n = nums.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++) {

            int complement = target - nums[i];

            if(map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{};
    }

    public static void main(String[] args) {

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        System.out.println("Array: " + Arrays.toString(nums));
        System.out.println("Target: " + target);

        int[] result = twoSum(nums, target);

        System.out.println("Indices: " + Arrays.toString(result));
    }
}