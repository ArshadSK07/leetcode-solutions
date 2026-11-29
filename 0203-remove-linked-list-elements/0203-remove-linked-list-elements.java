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
    public ListNode removeElements(ListNode head, int val) {
        ListNode temp = head;
        ListNode prev=new ListNode();
        while(head!=null && head.val == val){
            head=head.next;
        }
        while(temp!=null){
            if(temp.val==val){
                prev.next=temp.next;
            }else{
                prev=temp;
            }
            
            temp=temp.next;
        }
        return head;
    }
}