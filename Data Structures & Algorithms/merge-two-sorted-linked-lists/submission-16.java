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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        /*
        idea: check the current node on the list, detach the smaller one and attach it onto the list
        */
        ListNode res = new ListNode();
        ListNode cur = res;
        ListNode h1 = list1;
        ListNode h2 = list2;

        while (h1 != null && h2 != null) {
            int v1= h1.val;
            int v2 = h2.val;
            
            if (v1 < v2) {
                ListNode next = h1.next;
                //h1.next = null; // detach
                cur.next = h1;
                h1 = next;
                cur = cur.next;
            }
            else {
                ListNode next = h2.next;
                //h2.next = null;
                cur.next = h2;
                h2 = next;
                cur = cur.next;
            }
        }
        if (h1 != null) cur.next = h1;
        if (h2 != null) cur.next = h2;

        return res.next;
    }
}