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
        /*
        idea: create a copy of current node right after the current node, then copy the random pointer
        of the original node to its next node
        */ 
        if (head == null) return null;

        Node cur = head;
        while (cur != null) {
            Node next = cur.next;
            cur.next = new Node(cur.val);
            cur.next.next= next;
            cur = next;
        }

        cur = head;
        while (cur != null) {
            Node copy = cur.next;
            if (cur.random != null) copy.random = cur.random.next;
            cur = cur.next.next;
        }

        Node res = head.next;
        cur = head;
        while (cur != null) {
            Node copy = cur.next;
            cur.next = copy.next;
            
            if (copy.next != null) copy.next = copy.next.next;
            cur = cur.next;
        }
        return res;
    }
}
