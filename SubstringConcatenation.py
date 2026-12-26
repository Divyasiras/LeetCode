
class Solution(object):
    def findSubstring(self, s, words):
        """
        :type s: str
        :type words: List[str]
        :rtype: List[int]
        """

        # Step 1: Initialize the result
        result = []

        # Step 2: Calculate word and string lengths
        if not words:
            return result

        wordLen = len(words[0])
        wordCount = len(words)
        totalLen = wordLen * wordCount

        # Step 3: Check if the string is long enough
        if len(s) < totalLen:
            return result

        # Step 4: Store the frequency of each word
        wordMap = {}

        for word in words:
            wordMap[word] = wordMap.get(word, 0) + 1

        # Step 5: Check each possible starting offset
        for offset in range(wordLen):

            left = offset
            seen = {}
            count = 0

            # Step 6: Traverse the string in word-sized chunks
            for right in range(offset, len(s) - wordLen + 1, wordLen):

                word = s[right:right + wordLen]

                # Step 7: Reset the window if word is not required
                if word not in wordMap:
                    seen.clear()
                    count = 0
                    left = right + wordLen
                    continue

                # Step 8: Add the current word to the window
                seen[word] = seen.get(word, 0) + 1
                count += 1

                # Step 9: Remove extra occurrences
                while seen[word] > wordMap[word]:
                    leftWord = s[left:left + wordLen]
                    seen[leftWord] -= 1
                    count -= 1
                    left += wordLen

                # Step 10: Check if all words are matched
                if count == wordCount:
                    result.append(left)

                    # Move the window forward
                    leftWord = s[left:left + wordLen]
                    seen[leftWord] -= 1
                    count -= 1
                    left += wordLen

        # Step 11: Return all starting indices
        return result
