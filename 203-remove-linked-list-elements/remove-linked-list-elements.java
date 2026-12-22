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
    public ListNode removeElements(ListNode head, int val) {
        if (head == null) {
            return null;
        }

        while (head != null && head.val == val) {
            head = head.next;
        }

        // khali krke [] de rha h...
        if (head == null) {
            return null;
        }

        ListNode temp = head;
        ListNode next = temp.next;

        while (next != null) {
            if (next.val == val) {
                temp.next = next.next;
                next = temp.next;
            } else {
                temp = next;
                next = next.next;
            }
        }
        return head;
    }
}