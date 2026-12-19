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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        /*
        idea: add both numbers and make a new list, beware of carry
        */
        ListNode res = new ListNode();
        ListNode cur = res;
        int carry = 0;
        ListNode n1 = l1;
        ListNode n2 = l2;

        while (n1 != null && n2 != null) {
            int sum = n1.val + n2.val + carry;
            if (sum >= 10) {
                carry = 1;
                sum -= 10;
            }
            else carry = 0;
            cur.next = new ListNode(sum);
            cur = cur.next;
            n1 = n1.next;
            n2 = n2.next;
        }
        while (n1 != null) {
            int sum = n1.val + carry;
            if (sum >= 10) {
                carry = 1;
                sum -= 10;
            }
            else carry = 0;

            cur.next = new ListNode(sum);
            cur = cur.next;
            n1 = n1.next;
        }
        while (n2 != null) {
            int sum = n2.val + carry;
            if (sum >= 10) {
                carry = 1;
                sum -= 10;
            }
            else carry = 0;

            cur.next = new ListNode(sum);
            cur = cur.next;
            n2 = n2.next;
        }
        if (carry > 0) cur.next = new ListNode(1);
        return res.next;
    }
}
