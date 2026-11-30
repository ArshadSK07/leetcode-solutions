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
        ListNode dummy = new ListNode(-1,null); // just to start a linked list
        ListNode curr = dummy; // to hold reference of current data 
        ListNode t1 = l1;
        ListNode t2 = l2;
        int carry=0;
        while(t1 != null && t2 != null){
            int sum=t1.val + t2.val + carry;
            ListNode temp = new ListNode(sum % 10, null);
            curr.next=temp;
            curr = temp;
            t1 = t1.next;
            t2 = t2.next;
            carry = sum/10;
        }
        while(t1 != null){
            int sum=t1.val+carry;
            ListNode temp = new ListNode(sum % 10, null);
            curr.next=temp;
            curr = temp;
            t1 = t1.next;
            carry= sum/10;
        }
        while(t2 != null){
            int sum=t2.val+carry;
            ListNode temp = new ListNode(sum % 10, null);
            curr.next=temp;
            curr = temp;
            t2 = t2.next;
            carry= sum/10;
        }
        if(carry != 0){
            ListNode temp = new ListNode(carry, null);
            curr.next=temp;
            curr = temp;
        }
        return dummy.next;
    }
}