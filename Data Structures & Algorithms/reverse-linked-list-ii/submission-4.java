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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        /*
        idea: have a dummyhead and a dummytail, dummy tail for when we are in range, and then after 
        reversing, reattach reversed list into the list
        */  
        ListNode dumHead = new ListNode();
        ListNode cur = dumHead;
        ListNode cur_r = null;
        ListNode start = cur;
        ListNode tail = null;  // to keep track of the tail of the reversed list
        dumHead.next = head;
        
        int ind = 0;
        while (ind <= right) {
            if (ind < left) {
                start= cur;
                cur = cur.next;
            }
            else {
                ListNode next = cur.next;
                if (tail == null) tail = cur;
                cur.next = cur_r;
                cur_r = cur; 
                cur = next;
            }
            ind++;
        }
        // reattach
        start.next = cur_r;
        tail.next = cur;
        return dumHead.next;
    }
}