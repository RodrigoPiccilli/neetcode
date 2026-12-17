class Solution:
    def minWindow(self, s: str, t: str) -> str:
        
        if len(t) > len(s):
            return ""

        l = 0

        target = {}

        for c in t:
            target[c] = target.get(c, 0) + 1

        window = {}

        res = [-1, -1]
        resLen = float('inf')

        have = 0
        need = len(target)

        for r in range(len(s)):

            c = s[r]

            if c in target:
                window[c] = window.get(c, 0) + 1

                if window[c] == target[c]:
                    have += 1

            while have == need:

                lc = s[l]

                if r - l + 1 < resLen:
                    resLen = r - l + 1
                    res = [l, r]

                if lc in target:
                    window[lc] -= 1

                    if window[lc] < target[lc]:
                        have -= 1

                l += 1
        
        return "" if resLen == float('inf') else s[res[0]:res[1]+1]



