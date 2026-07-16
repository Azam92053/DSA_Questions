/*
 * @lc app=leetcode id=2 lang=java
 *
 * [2] Add Two Numbers
 */

// @lc code=start
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        if(l1 == null) return l2;
        if(l2 == null) return l1;

        ListNode currl1 = l1;
        ListNode currl2 = l2;
        ListNode ansList = new ListNode(-1);
        ListNode dummy = ansList;
        int carry = 0;
        
        while (currl1 != null && currl2 != null) {
            int sum = carry + currl1.val + currl2.val;
            
            if(sum >= 10){
                sum = sum - 10;
                carry = 1;
            }
            else{
                carry = 0;
            }
            dummy.next = new ListNode(sum);
            currl1 = currl1.next;
            currl2 = currl2.next;
            dummy = dummy.next;            
        }
        
        while (currl1 != null) {
            int sum = currl1.val + carry;
            if(sum >= 10){
                sum = sum - 10;
                carry = 1;
            }
            else{
                carry = 0;
            }
            dummy.next = new ListNode(sum);
            dummy = dummy.next;
            currl1 = currl1.next;
        }
        while (currl2 != null) {
            int sum = currl2.val + carry;
            if(sum >= 10){
                sum = sum - 10;
                carry = 1;
            }
            else{
                carry = 0;
            }
            dummy.next =  new ListNode(sum);
            dummy = dummy.next;
            currl2 = currl2.next;
        }

        if(carry == 1){
            dummy.next = new ListNode(1);
        }
        return ansList.next;        
    }
}
// @lc code=end

