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
    public static ListNode middle(ListNode head){
        ListNode slow=head;
        ListNode fast = head.next;
        while(fast != null && fast.next!= null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    public static ListNode mergeSort(ListNode head){
        if(head == null || head.next== null) return head;
        ListNode mid=middle(head);
        ListNode lefthead = head;
        ListNode righthead=mid.next;
        mid.next=null;
        lefthead = mergeSort(lefthead);
        righthead= mergeSort(righthead);
        return merge(lefthead,righthead);
    }
    public static ListNode merge(ListNode list1,ListNode list2){
        ListNode dummy = new ListNode(-1);
        ListNode temp=dummy,t1=list1,t2=list2;
        while(t1!=null && t2 != null){
            if(t1.val < t2.val){
                temp.next=t1;
                temp=t1;
                t1=t1.next;
            }else{
                temp.next=t2;
                temp=t2;
                t2=t2.next;
            }
        }
        while(t1 != null){
            temp.next=t1;
            temp=t1;
            t1=t1.next;
        }
        while( t2 != null){
            temp.next=t2;
            temp=t2;
            t2=t2.next;
        }
        return dummy.next;
    }
    public ListNode sortList(ListNode head) {
        return mergeSort(head);
    }
}