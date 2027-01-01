class Solution:
    def minWindow(self, s: str, t: str) -> str:

        if len(s) < len(t):
            return ""

        
        target = Counter(t)

        window = {}

        l = 0

        have = 0
        need = len(target)

        resLen = float('inf')
        res = [-1, -1]

        for r in range(len(s)):

            c = s[r]

            if c in target:
                window[c] = window.get(c, 0) + 1

                if window[c] == target[c]:
                    have += 1

            while have == need:

                lc = s[l]

                if r - l + 1 < resLen:
                    res = [l, r]
                    resLen = r - l + 1

                if lc in target:

                    window[lc] -= 1

                    if window[lc] < target[lc]:
                        have -= 1

                
                l += 1

        return s[res[0] : res[1] + 1] if resLen < float('inf') else ""
            


        