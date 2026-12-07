class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:

        buckets = []

        for i in range(len(nums) + 1):
            buckets.append([])
        
        freq = defaultdict(int)

        for n in nums:
            freq[n] += 1

        for key, val in freq.items():
            buckets[val].append(key)

        res = []

        for i in reversed(range(len(buckets))):

            if buckets[i]:
                res.extend(buckets[i])
                if len(res) == k:
                    break

        return res

