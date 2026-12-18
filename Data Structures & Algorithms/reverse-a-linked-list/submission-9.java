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
    public ListNode reverseList(ListNode head) {
        /*
        idea: have 2 pointers, a cur and a next, detach cur from next and put cur on top of the reversed
        list
        */
        ListNode resHead = null;
        ListNode cur = head;

        while (cur != null) {
            ListNode next = cur.next;
            cur.next = resHead;
            resHead = cur;
            cur = next;
        }
        return resHead;

    }
}
