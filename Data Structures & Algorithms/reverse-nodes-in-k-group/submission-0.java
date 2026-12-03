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
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head==null || k==1) return head;

        ListNode dummy = new ListNode(0, head);
        ListNode prevGroupTail = dummy;

        while(true){
            ListNode groupTail = prevGroupTail;
            for(int i = 0;i<k;i++){
                groupTail = groupTail.next;
                if(groupTail == null){
                    return dummy.next;
                }
            }

            ListNode groupHead = prevGroupTail.next;
            ListNode nextGroupHead = groupTail.next;

            ListNode prev = nextGroupHead;
            ListNode curr = groupHead;

            while(curr!=nextGroupHead){
                ListNode tmp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = tmp;
            }

            prevGroupTail.next = groupTail;
            prevGroupTail = groupHead;
        }

    }
}
