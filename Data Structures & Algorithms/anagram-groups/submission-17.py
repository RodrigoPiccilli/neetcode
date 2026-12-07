class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:

        res = {}

        for s in strs:
            count = [0] * 26
            
            for c in s:
                idx = ord(c) - ord('a')
                count[idx] += 1

            key = ",".join(str(x) for x in count)

            if key not in res:
                res[key] = []

            res[key].append(s)

        return list(res.values())