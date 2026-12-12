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
    public ListNode getIntersectionNode(ListNode head1, ListNode head2) {
        Set<ListNode> set = new HashSet();
        ListNode temp = head1;
        while(temp!=null){
            set.add(temp);
            temp = temp.next;
        }
        temp = head2;
        while(temp!=null){
            if(set.contains(temp)) return temp;
            temp = temp.next;
        }
        return null;
    }
}