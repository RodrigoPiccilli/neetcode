class Solution:
    def checkInclusion(self, s1: str, s2: str) -> bool:

        if len(s1) > len(s2):
            return False

        count = {}
        match = {}

        for c in s1:
            count[c] = count.get(c, 0) + 1

        l = 0

        for r in range(len(s2)):

            match[s2[r]] = match.get(s2[r], 0) + 1

            if r - l + 1 > len(s1):
                match[s2[l]] -= 1
                if match[s2[l]] == 0:
                    match.pop(s2[l])
                l += 1

            if match == count:
                return True

        return False
            




        