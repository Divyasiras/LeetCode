class Solution(object):
    def longestPalindrome(self, s):
        """
        :type s: str
        :rtype: str
        """
 
        start = 0
        maxLength = 0

        for i in range(len(s)):

            # Odd length palindrome
            left = i
            right = i

            while left >= 0 and right < len(s) and s[left] == s[right]:
                if right - left + 1 > maxLength:
                    start = left
                    maxLength = right - left + 1

                left -= 1
                right += 1

            # Even length palindrome
            left = i
            right = i + 1

            while left >= 0 and right < len(s) and s[left] == s[right]:
                if right - left + 1 > maxLength:
                    start = left
                    maxLength = right - left + 1

                left -= 1
                right += 1

        return s[start:start + maxLength]
