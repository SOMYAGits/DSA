/*
Problem: Find Sum of Array Elements
Platform: DSA Practice
Topic: Recursion
Pattern: Recursion + Array Traversal

Approach:
Start from index 0.
Add the current element to the sum.
Recursively move to the next index.
Stop when index reaches the array length.

Example:
Input:  [1, 2, 3, 4, 5]
Output: 15

Base Case:
If i == arr.length, return 0.

Time Complexity: O(n)
Reason: Each array element is visited once.

Space Complexity: O(n)
Reason: n recursive calls are stored in the call stack.
*/

public class SumOfArrayelem {
    static int arraySum(int[] arr,int i){
       if(i==arr.length)
            return 0;

       return arr[i]+arraySum(arr,i+1);
    }

    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int n=arr.length;

        for(int x:arr){
            System.out.print(x+" ");
        }
        System.out.println();

        System.out.println("Sum of the array elements are:");
        System.out.println(arraySum(arr,0));

    }
}