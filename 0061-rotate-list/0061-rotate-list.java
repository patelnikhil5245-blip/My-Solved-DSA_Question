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
    public ListNode rotateRight(ListNode head, int k) {
        ListNode temp = head;
        if (head == null || head.next == null || k == 0) {
            return head;
        }
        int n = 1;
        while (temp.next != null) {
            n++;
            temp = temp.next;
        }
        k = k % n;

        if (k == 0) {
            return head;
        }

        temp.next = head;

        int m = n - k;

        while (m > 0) {
            temp = temp.next;
            m--;
        }

        ListNode newHead = temp.next;
        temp.next = null;

        return newHead;
    }
}