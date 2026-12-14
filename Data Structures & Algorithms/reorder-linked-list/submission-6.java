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

        Stack<ListNode> stack = new Stack<>();

        ListNode temp = head;

        int size = 0;

        while(temp != null) {
            stack.push(temp);
            size++;
            temp = temp.next;
        }
 
        temp = head;

        for(int i = 0; i < size / 2; i++) {
            
            ListNode next = temp.next;

            ListNode n = stack.pop();

            temp.next = n;

            temp.next.next = next;

            temp = next;

        }

        temp.next = null;
        
    }
}
