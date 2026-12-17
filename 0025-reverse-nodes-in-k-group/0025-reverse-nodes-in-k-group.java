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
    public static void reverse(ListNode head){
        ListNode pre=null,temp=head;
        while(temp!=null){
            ListNode front=temp.next;
            temp.next=pre;
            pre=temp;
            temp=front;
        }
        
    }
    public static ListNode getKthNode(ListNode head , int k){
        k-=1;
        ListNode temp=head;
        while(temp!=null && k>0){
            k--;
            temp=temp.next;
        }
        return temp;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head;
        ListNode prev=null;
        while(temp != null){
            ListNode kthNode = getKthNode(temp,k);
            if(kthNode == null){
                if(prev != null)
                    prev.next=temp;
                break;
            }
            ListNode next=kthNode.next;
            kthNode.next=null;
            reverse(temp);
            if(temp==head) head=kthNode;
            else   prev.next=kthNode;
            prev=temp;
            temp=next;
        }
        return head;
    }
}