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

    public static ListNode reverse(ListNode head,ListNode endpoint){
        ListNode temp=head;
        ListNode prev=endpoint;
        while(temp != endpoint){
            ListNode front=temp.next;
            temp.next=prev;
            prev=temp;
            temp=front;
        }
        return prev;
    }
    public ListNode reverseBetween(ListNode head, int left, int right) {
        int idx=0;
        ListNode temp = head;
        ListNode beforeLeft=null;
        ListNode leftnode =null;
        ListNode endpoint = null;
        while(temp != null){
            idx++;
            if(idx +1 == left){
                beforeLeft=temp;
            }else if ( idx == left){
                leftnode=temp;
            }else if(idx== right+1 ){
                endpoint=temp;
            }
            temp=temp.next;
        }
        if(left == 1){
            return reverse(head,endpoint);
        }
        if(beforeLeft != null)
            beforeLeft.next=reverse(leftnode,endpoint);
        return head;
    }
}