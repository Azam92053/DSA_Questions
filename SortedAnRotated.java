// Q1. Check if Array is Sorted and Rotated   [1 Mark — Easy]
// Given an array nums, return true if the array was originally sorted in non-decreasing order and then rotated some number of positions (including zero). There may be duplicates.
// The array [3,4,5,1,2] is sorted and rotated. [2,1,3,4] is not.
// Example:
// Input: nums = [3, 4, 5, 1, 2]
// Output: true

// Input: nums = [2, 1, 3, 4]
// Output: false

// Input: nums = [1, 2, 3]
// Output: true (rotated 0 times)
// Evaluating: Count breaks where nums[i] > nums[i+1], at most 1 break allowed + wrap-around check, O(n) time O(1) space, edge cases (all same, already sorted)


import java.util.Scanner;

public class SortedAnRotated {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println(solve(arr, n));


        sc.close();
    }

    public static boolean solve(int[] arr, int n){
        int countBreak = 0;

        for(int i = 0; i < n - 1; i++){
            if(arr[i] > arr[i + 1])
                countBreak++;
            if(countBreak > 1){
                return false;
            }
        }

        if(countBreak == 1 && arr[0] < arr[n - 1]){
            return false;
        }
        return true;
    }
}
