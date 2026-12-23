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
    public ListNode deleteDuplicates(ListNode head) {
        if(head == null){
            return null;
        }
        // ListNode a = head;
        // ListNode temp = head.next;
        // ListNode next = head.next.next;

        // while(next != null && next.next != null){
        //     if(temp.val == next.val){
        //         a.next = next.next;  // point krta h sirf next ko
        //         temp = next.next;
        //         next = temp.next;
        //     }else{
        //         a = temp;
        //         temp = next;
        //         next = next.next;
        //     }
        // }
        // return head;


        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode curr = dummy;
        ListNode next = head;

        while(next != null){
            if(next.next != null && next.val == next.next.val){
                // continuous duplicate find krne ke liye because sorted h...duplicate agar hoga continously hoga...
                while (next.next != null && next.val == next.next.val) {
                    next = next.next;
                }
                curr.next = next.next;
                next = next.next;
            } else {
                curr = next;
                next = next.next;
            }
        }
        return dummy.next;
    }
}