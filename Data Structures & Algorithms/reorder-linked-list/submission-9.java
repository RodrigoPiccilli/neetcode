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

        ListNode slow = head;
        ListNode fast = head.next;

        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode temp = slow.next;
        slow.next = null;

        ListNode second = null;

        while(temp != null) {

            ListNode cur = temp;
            temp = temp.next;
            cur.next = second;
            second = cur;

        }


        ListNode dummy = new ListNode();
        ListNode traverse = dummy;

        while(head != null || second != null) {

            if(head != null) {
                traverse.next = head;
                head = head.next;
                traverse = traverse.next;
            }

            if(second != null) {
                traverse.next = second;
                second = second.next;
                traverse = traverse.next;
            }


        }

        head = dummy.next;
        
    }   
}
