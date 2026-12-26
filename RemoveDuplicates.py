
class Solution(object):
    def removeDuplicates(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """

        # Step 1: Check if the array is empty
        if len(nums) == 0:
            return 0

        # Step 2: Initialize the pointer for unique elements
        i = 0

        # Step 3: Traverse the array
        for j in range(1, len(nums)):

            # Step 4: Check if the current element is unique
            if nums[j] != nums[i]:

                # Step 5: Move the unique element forward
                i += 1
                nums[i] = nums[j]

        # Step 6: Return the count of unique elements
        return i + 1
