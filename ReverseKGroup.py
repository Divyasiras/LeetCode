
# Definition for singly-linked list.
# class ListNode(object):
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution(object):
    def reverseKGroup(self, head, k):
        """
        :type head: Optional[ListNode]
        :type k: int
        :rtype: Optional[ListNode]
        """

        # Step 1: Create a dummy node
        dummy = ListNode(0)
        dummy.next = head

        groupPrev = dummy

        # Step 2: Process the linked list in groups of k
        while True:

            # Step 3: Find the kth node of the current group
            kth = groupPrev

            for i in range(k):
                kth = kth.next

                # If fewer than k nodes remain, stop
                if kth is None:
                    return dummy.next

            # Step 4: Store the next group's starting node
            groupNext = kth.next

            # Step 5: Reverse the current group
            prev = groupNext
            curr = groupPrev.next

            while curr != groupNext:
                temp = curr.next
                curr.next = prev
                prev = curr
                curr = temp

            # Step 6: Update the connections
            temp = groupPrev.next
            groupPrev.next = kth
            groupPrev = temp

        return dummy.next
