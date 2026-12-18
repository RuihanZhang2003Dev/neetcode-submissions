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
    public void reorderList(ListNode head) {
        /*
        idea: get the half of the list, reverse it and merge it with first half
        */
        // get length
        ListNode cur = head;
        int len = 0;
        while (cur != null) {
            cur = cur.next;
            len++;
        }
        // get half 
        int half = len /2;
        int ind = 0;
        cur = head;
        while (ind < half) {
            cur = cur.next;
            ind++;
        }
        
        // detach and reverse
        ListNode h2 = cur.next;
        cur.next = null;
        cur = head;

        ListNode reversed = null;
        while (h2 != null) {
            ListNode next = h2.next;
            h2.next = reversed;
            reversed = h2;
            h2 = next;
        }
        
        // merge
        while (reversed != null) {
            ListNode next = cur.next;
            cur.next = reversed;
            reversed = reversed.next;
            cur.next.next = next;
            cur = next;
        }
        
    }
}
