      /*
      Problem: Find Minimum and Maximum Element in an Array
      Platform: GFG
      Topic: Arrays, Recursion
      Pattern: Recursion + Array Traversal

      Approach:
      Start from the last element using recursion.
      For each element, compare it with the minimum and maximum
      of the remaining array.
      Return the final minimum and maximum.

      Example:
      Input:  [3, 1, 5, 2, 4]
      Output: [1, 5]

      Base Case:
      When i reaches the last element, it is both min and max.

      Time Complexity: O(n)
      Reason: Each array element is visited once.

      Space Complexity: O(n)
      Reason: Recursive calls use O(n) stack space.
      */

      import java.util.ArrayList;

      public class MinMaxArray_Recursion {

          public static ArrayList<Integer> getMinMax(int[] arr) {
              return minMax(0, arr);
          }

          public static ArrayList<Integer> minMax(int i, int[] arr) {

              ArrayList<Integer> result = new ArrayList<>();

              // Base case
              if(i == arr.length - 1) {
                  result.add(arr[i]);
                  result.add(arr[i]);
                  return result;
              }

              result = minMax(i + 1, arr);

              int currentMin = Math.min(arr[i], result.get(0));
              int currentMax = Math.max(arr[i], result.get(1));

              ArrayList<Integer> answer = new ArrayList<>();
              answer.add(currentMin);
              answer.add(currentMax);

              return answer;
          }

          public static void main(String[] args) {

              int[] arr = {3, 1, 5, 2, 4};

              System.out.print("Array: ");

              for(int x : arr) {
                  System.out.print(x + " ");
              }

              ArrayList<Integer> result = getMinMax(arr);

              System.out.println();
              System.out.println("Minimum: " + result.get(0));
              System.out.println("Maximum: " + result.get(1));
          }
 }

