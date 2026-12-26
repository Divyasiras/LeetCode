
class Solution(object):
    def removeElement(self, nums, val):
        """
        :type nums: List[int]
        :type val: int
        :rtype: int
        """

        # Step 1: Initialize the position pointer
        k = 0

        # Step 2: Traverse the array
        for i in range(len(nums)):

            # Step 3: Check if the element is not equal to val
            if nums[i] != val:

                # Step 4: Place the valid element at position k
                nums[k] = nums[i]

                # Step 5: Move the pointer forward
                k += 1

        # Step 6: Return the count of remaining elements
        return k
