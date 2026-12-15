# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def reverseKGroup(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:

        dummy = ListNode(next=head)
        prevList = nextList = newHead = dummy

        while nextList:

            for _ in range(k):
                nextList = nextList.next
                if not nextList:
                    return newHead

            end = nextList
            nextList = nextList.next
            end.next = None

            begin = prevList.next
            prevList.next = None

            self.reverseList(begin)

            if newHead == dummy:
                newHead = end

            prevList.next = end
            begin.next = nextList

            prevList = begin
            nextList = prevList

        return newHead

    
    def reverseList(self, head):

        prev = None

        while head:

            tmp = head
            head = head.next
            tmp.next = prev
            prev = tmp


        return prev

        


            

            


        