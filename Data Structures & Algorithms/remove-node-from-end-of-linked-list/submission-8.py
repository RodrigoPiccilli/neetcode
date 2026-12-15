# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def removeNthFromEnd(self, head: Optional[ListNode], n: int) -> Optional[ListNode]:

        fast = head

        while n > 0:
            fast = fast.next
            n -= 1

        dummy = ListNode(next=head)
        traverse = dummy
        while fast:
            traverse = traverse.next
            fast = fast.next

        traverse.next = traverse.next.next

        return dummy.next
        