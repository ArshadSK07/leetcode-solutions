/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public int length(ListNode head){
        int cnt=0;
        while(head!=null){
            cnt++;
            head=head.next;
        }
        return cnt;
    }
    public ListNode collide(ListNode small , ListNode big, int d){
        ListNode temp1=small,temp2= big;
        while(d>0){
            d--;
            temp2=temp2.next;
        }
        while(temp1!=temp2){
            temp1=temp1.next;
            temp2 = temp2.next;
        }
        return temp1;
    }
    public ListNode getIntersectionNode(ListNode head1, ListNode head2) {
        int n1=length(head1);
        int n2=length(head2);
        if(n1<n2) return collide(head1,head2,n2-n1);
        return collide(head2,head1,n1-n2);
    }
}