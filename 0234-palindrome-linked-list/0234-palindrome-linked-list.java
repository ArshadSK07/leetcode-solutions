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
    public ListNode reverse(ListNode head) {
        ListNode pre=null,temp=head;
        while(temp!=null){
            ListNode front=temp.next;
            temp.next=pre;
            pre=temp;
            temp=front;
        }
        return pre;
    }
    public boolean isPalindrome(ListNode head) {
        // step 1 find middle if it even length we need to find first mid 
        // reverse second half of the linked list store it in new head
        // now compare the first half and reversed second half 
        // before returning again reverse the half which we reversed previously 
        // s1 find first mid 
        ListNode slow=head;//it stops at fist mid in case even or in case odd it stops at the mid itself
        ListNode fast=head;
        while(fast.next!= null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        } 
        ListNode newhead=reverse(slow.next);
        ListNode first=head;
        ListNode second=newhead;
        while(second != null){
            if(first.val != second.val ){
                reverse(newhead);
                return false;
            }
            first=first.next;
            second=second.next;
        }
        reverse(newhead);
        return true;

    }
}