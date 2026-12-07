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
    public ListNode middleNode(ListNode head) {
        // brute force 
        // first we count the length of the ll 
        // find the middle (cnt/2)+1
        // traverse the till the middle node and return it
        ListNode temp = head;
        int cnt=0;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        int m=(cnt/2)+1;
        temp=head;
        while(temp != null){
            m--;
            if(m==0) return temp;
            temp=temp.next;
        }
        return null;

    }
}