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
        // idea: have a cur with ind and prev with ind -n, when cur reaches the end, remove the next prev

        int remove = -n;
        ListNode dummyHead = new ListNode();
        ListNode prev = dummyHead;
        prev.next = head;
        ListNode cur = head;

        while (cur != null) {
            if (remove >= 0) prev = prev.next;
            if (cur.next == null) {
                prev.next= prev.next.next;
                break;
            }
            cur = cur.next;
            remove++;
        }
        return dummyHead.next;
    }
}
