/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
       //  optimal
       // step 1 insert copies in between the original nodes
       Node temp = head;
       while(temp != null){
            Node copy= new Node(temp.val);
            copy.next=temp.next;
            temp.next=copy;
            temp=temp.next.next;
       }
       // step 2 connecting random to copies that are inserted
       temp = head;
       while(temp != null){
            Node copy=temp.next;
            copy.random=(temp.random)==null?null:temp.random.next;
            temp=temp.next.next;
       }
       // step 3 : connecting all copies by removing it from orginal list
       temp = head;
       Node dummy= new Node(-1);
       Node res= dummy;
       while(temp != null){
            res.next=temp.next;
            temp.next=temp.next.next;
            res=res.next;
            temp=temp.next;
            
       }
       return dummy.next;
    }
}