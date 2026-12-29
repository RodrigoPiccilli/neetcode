# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def reorderList(self, head: Optional[ListNode]) -> None:
        
        slow = head
        fast = head.next

        while fast and fast.next:
            slow = slow.next
            fast = fast.next.next

        tmp = slow.next
        slow.next = None

        second = None

        while tmp:
            nxt = tmp
            tmp = tmp.next
            nxt.next = second
            second = nxt

        

        dummy = ListNode(next=head)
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


