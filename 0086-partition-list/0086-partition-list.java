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
    public ListNode partition(ListNode head, int x) {
        ListNode dummyleft=new ListNode(-1);
        ListNode dummyright = new ListNode(-1);
        ListNode res1=dummyleft;
        ListNode res2=dummyright;
        ListNode temp=head;
        while(temp != null){
            if(temp.val < x){
                res1.next=temp;
                res1=res1.next;
            }else{
                res2.next=temp;
                res2=res2.next;
            }
            temp=temp.next;
        }
        res2.next=null;
        res1.next=dummyright.next;
        return dummyleft.next;
    }
}