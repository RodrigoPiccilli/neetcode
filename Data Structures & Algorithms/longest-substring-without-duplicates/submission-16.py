class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:

        l = 0
        seen = {}

        res = 0

        for r, c in enumerate(s):

            res = max(len(seen), res)

            if c in seen:

                lastIdx = seen[c]

                while l != lastIdx + 1:
                    seen.pop(s[l])
                    l += 1

            seen[c] = r



        return max(len(seen), res)






