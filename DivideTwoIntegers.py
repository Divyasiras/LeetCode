
class Solution(object):
    def divide(self, dividend, divisor):
        """
        :type dividend: int
        :type divisor: int
        :rtype: int
        """

        # Step 1: Define the 32-bit integer limits
        MAX_INT = 2**31 - 1
        MIN_INT = -(2**31)

        # Step 2: Handle integer overflow
        if dividend == MIN_INT and divisor == -1:
            return MAX_INT

        # Step 3: Determine the sign of the result
        negative = (dividend < 0) != (divisor < 0)

        # Step 4: Convert both numbers to positive values
        dividend = abs(dividend)
        divisor = abs(divisor)

        # Step 5: Initialize the quotient
        quotient = 0

        # Step 6: Subtract the largest possible multiples
        while dividend >= divisor:

            temp = divisor
            multiple = 1

            # Double the divisor using bit shifting
            while dividend >= (temp << 1):
                temp = temp << 1
                multiple = multiple << 1

            # Subtract and update the quotient
            dividend -= temp
            quotient += multiple

        # Step 7: Apply the correct sign
        if negative:
            quotient = -quotient

        # Step 8: Return the result
        return quotient
