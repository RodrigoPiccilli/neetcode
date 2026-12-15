# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def reorderList(self, head: Optional[ListNode]) -> None:

        slow, fast = head, head.next

        while fast and fast.next:
            slow = slow.next
            fast = fast.next.next

        partition = slow.next
        
        slow.next = None

        head2 = None

        while partition:

            temp = partition.next
            partition.next = head2
            head2 = partition
            partition = temp

        while head2:
            tmp1, tmp2 = head.next, head2.next
            head.next = head2
            head2.next = tmp1
            head, head2 = tmp1, tmp2