/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {

        Node traverse = head;

        Map<Node, Node> map = new HashMap<>();

        while(traverse != null) {
            map.put(traverse, new Node(traverse.val));
            traverse = traverse.next;
        }

        Node dummy = new Node(-1);
        dummy.next = head;
        Node res = dummy;

        while(head != null) {
            dummy.next = map.get(head);
            dummy.next.next = map.get(head.next);
            dummy.next.random = map.get(head.random);
            head = head.next;
            dummy = dummy.next;
        }

        return res.next;
        
    }
}
