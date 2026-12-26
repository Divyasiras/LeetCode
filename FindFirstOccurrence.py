
class Solution(object):
    def strStr(self, haystack, needle):
        """
        :type haystack: str
        :type needle: str
        :rtype: int
        """

        # Step 1: Calculate the lengths of both strings
        n = len(haystack)
        m = len(needle)

        # Step 2: Traverse the haystack string
        for i in range(n - m + 1):

            # Step 3: Compare the substring with needle
            if haystack[i : i + m] == needle:

                # Step 4: Return the first matching index
                return i

        # Step 5: Return -1 if no match is found
        return -1
