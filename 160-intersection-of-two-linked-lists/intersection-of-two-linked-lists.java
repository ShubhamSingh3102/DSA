/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        if(headA == null || headB == null){
            return null;
        }

        ListNode temp1 = headA;
        int lenA = 0;
        ListNode temp2 = headB;
        int lenB = 0;

        while(temp1 != null){
            lenA++;
            temp1 = temp1.next;
        }

        while(temp2 != null){
            lenB++;
            temp2 = temp2.next;
        }

        temp1 = headA;
        temp2 = headB;

        // now longer wala ko lenA - lenB se aage badhao...
        int longer = Math.abs(lenA - lenB);

            if(lenA > lenB){
                for(int i = 0; i < longer; i++){
                    temp1 = temp1.next;
                }
            }
            else if(lenB > lenA){
                 for(int i = 0; i < longer; i++){
                    temp2 = temp2.next;
                }
            }


        // aab equal length h intersection se agar intersection h toh...
        // jab tk refrence same nhi ho jaata aage badhte raho...
        while(temp1 != temp2){
            temp1 = temp1.next;
            temp2 = temp2.next;
        }

        // if refrence same
        if(temp1 == temp2){
            return temp1;
        }else{
            return null;
        }
    }
}