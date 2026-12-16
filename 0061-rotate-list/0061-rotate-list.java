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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null) return head;
        int len =1;
        ListNode tail=head;
        while(tail.next!= null){
            len++;
            tail=tail.next;
        }
        if(k%len == 0) return head;
        k=k%len;
        ListNode temp = head;
        int stepsToNewTail = len-k-1;
        for (int i = 0; i < stepsToNewTail; i++) {
            temp = temp.next;
        }
        ListNode newhead=temp.next;
        temp.next=null;
        tail.next=head;
        return newhead;
    }
}