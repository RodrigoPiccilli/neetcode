# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:    
    def mergeKLists(self, lists: List[Optional[ListNode]]) -> Optional[ListNode]:
        
        # Start with Empty List, called l1
        # Merge l1 and lists[0]
        # Push the merged list to lists.
        # Continue until only one list remains.

        if not lists:
            return None

        while len(lists) != 1:
            l1 = lists.pop()
            l2 = lists.pop()
            lists.append(self.mergeLists(l1, l2))

        return lists[0]

    def mergeLists(self, head1, head2):

        dummy = ListNode()
        traverse = dummy

        while head1 and head2:

            if head1.val < head2.val:
                traverse.next = head1
                head1 = head1.next
            else:
                traverse.next = head2
                head2 = head2.next

            traverse = traverse.next

        if not head1:
            traverse.next = head2
        
        if not head2:
            traverse.next = head1

        return dummy.next




