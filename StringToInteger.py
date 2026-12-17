class Solution(object):
    def myAtoi(self, s):
        """
        :type s: str
        :rtype: int
        """

        INT_MIN = -2**31
        INT_MAX = 2**31 - 1

        i = 0
        n = len(s)
        sign = 1
        result = 0

        # Step 1: Ignore leading whitespaces
        while i < n and s[i] == ' ':
            i += 1

        # Step 2: Check the sign
        if i < n and (s[i] == '+' or s[i] == '-'):
            if s[i] == '-':
                sign = -1
            i += 1

        # Step 3: Convert digits into integer
        while i < n and '0' <= s[i] <= '9':
            digit = ord(s[i]) - ord('0')

            result = result * 10 + digit

            # Step 4: Check 32-bit integer range
            if sign * result > INT_MAX:
                return INT_MAX

            if sign * result < INT_MIN:
                return INT_MIN

            i += 1

        # Step 5: Return final integer
        return sign * result
