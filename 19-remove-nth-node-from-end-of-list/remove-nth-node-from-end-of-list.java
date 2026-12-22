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

        // if (head == null || head.next == null) {
        //     return null;
        // }

        // ListNode slow = head;
        // ListNode fast = head;

        // for(int i = 1; i <= n; i++){
        //     fast = fast.next;
        // }

        // // we have to delete head node
        // if(fast == null){
        //     return head.next;
        // }

        // while(fast != null && fast.next != null){
        //     slow = slow.next;
        //     fast = fast.next;
        // }

        // slow.next = slow.next.next;

        // return head;


        if(head == null || head.next == null){
            return null;
        }

        ListNode temp = head;
        int length = 0;

        while (temp != null){
            length++;
            temp = temp.next;
        }

        int rem = length - n;

        if(rem == 0){
            return head.next;
        }

        temp = head;
        ListNode next = head.next;

        for(int i = 1; i < rem; i++){
            temp = temp.next;
            next = next.next;
        }

        temp.next = next.next;

        return head;
    }
}