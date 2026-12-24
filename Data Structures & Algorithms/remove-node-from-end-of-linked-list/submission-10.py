# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def removeNthFromEnd(self, head: Optional[ListNode], n: int) -> Optional[ListNode]:
        
        dummy = ListNode(next=head)
        trail = head

        while n > 0:
            trail = trail.next
            n -= 1

        traverse = dummy

        while trail:
            traverse = traverse.next
            trail = trail.next

        traverse.next = traverse.next.next

        return dummy.next

        