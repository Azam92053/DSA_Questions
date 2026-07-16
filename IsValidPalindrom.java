// Q2. Valid Palindrome II (Allow One Deletion)   [1 Mark — Easy-Medium]
// Given a string s, return true if s can be a palindrome after deleting at most one character.
// Solve using two pointers. Explain your approach clearly.
// Example:
// Input: s = "abca"
// Output: true (remove 'b' or 'c')

// Input: s = "racecar"
// Output: true (already palindrome)

// Input: s = "abc"
// Output: false
// Evaluating: Two pointer from both ends, on mismatch try skipping left OR right, helper palindrome check on substring, O(n) time O(1) space

// Ans.2 


import java.util.Scanner;

public class IsValidPalindrom{
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(solve(s));
        sc.close();
    }

    public static boolean solve(String s){
        int start = 0;
        int end = s.length() - 1;

        while(start < end){
            if(s.charAt(start) == s.charAt(end)){
                start++;
                end--;
            }
            else{
                boolean left = isPalindrome(s, start + 1, end);
                boolean right = isPalindrome(s, start, end - 1);
                return left || right;
            }
        }
        return true;
    }
    public static boolean isPalindrome(String s , int l, int r){
        while(l < r){
            if(s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;

    }
}
