# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def reorderList(self, head: Optional[ListNode]) -> None:

        # Find the Middle

        slow = head
        fast = head.next

        while fast and fast.next:
            slow = slow.next
            fast = fast.next.next

        head2 = slow.next
        slow.next = None

        # Reverse List
        second = None

        while head2:

            tmp = head2
            head2 = head2.next
            tmp.next = second
            second =tmp

        dummy = ListNode()
        traverse = dummy

        while head or second:

            if head:
                traverse.next = head
                head = head.next
                traverse = traverse.next

            if second:
                traverse.next = second
                second = second.next
                traverse = traverse.next

        
        head = dummy.next
