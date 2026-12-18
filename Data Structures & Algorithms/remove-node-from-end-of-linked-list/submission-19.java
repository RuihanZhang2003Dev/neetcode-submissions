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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        // idea: find length and remove the node at len -n
        
        ListNode cur = head;
        int ind = 0;
        while (cur != null) {
            cur = cur.next;
            ind++;
        }
        if (ind == 1) return null;

        int remove = ind -n;
        ind = -1;
        ListNode dummyHead = new ListNode();
        cur = dummyHead;
        cur.next = head;

        while (cur != null) {
            if (ind +1 == remove) {
                cur.next = cur.next.next;
                break;
            }
            else {
                cur = cur.next;
                ind++;
            }
        }
        return dummyHead.next;
    }
}
