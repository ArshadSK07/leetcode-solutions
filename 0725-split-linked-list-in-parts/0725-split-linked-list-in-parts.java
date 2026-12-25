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
    public static int length(ListNode head){
        int len=0;
        ListNode temp = head;
        while(temp != null){
            len++;
            temp=temp.next;
        }
        return len;
    }
    public ListNode[] splitListToParts(ListNode head, int k) {
        int n=length(head);
        int rem=n%k;
        // int partsize=n/k;
        ListNode temp = head;
        ListNode [] ans = new ListNode[k];
        int idx=0;
        while(temp != null){
            ListNode temhead=temp;
            int partsize=n/k;
            if(rem >0){
                partsize++;
                rem--;
            }
            while( temp != null && partsize -1 >0 ){
                temp= temp.next;
                partsize--;
            }
            ListNode front =temp.next;
            temp.next=null;
            ans[idx++]=temhead;
            temp = front;
        }
        while(idx<k){
            ans[idx++]=null;
        }
        return ans;
    }
}