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
    public ListNode oddEvenList(ListNode head) {
        // brute force tc 0(n+n) ans sc o(n)
        if(head == null  || head.next == null) return head;
        ArrayList<Integer> list = new ArrayList();
        ListNode temp = head;
        while(temp != null && temp.next != null){
            list.add(temp.val);
            temp= temp.next.next;
        }
        if(temp != null) list.add(temp.val);
        temp=head.next;
        while(temp != null && temp.next != null){
            list.add(temp.val);
            temp= temp.next.next;
        }
        if(temp != null) list.add(temp.val);
        int i=0;
        temp = head;
        while(temp != null){
            temp.val=list.get(i);
            i++;
            temp= temp.next;
        }
        return head;
    }
}