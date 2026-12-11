class Solution:
    def maxSlidingWindow(self, nums: List[int], k: int) -> List[int]:

        res = []

        window = defaultdict(int)

        l = 0

        for i in range(k):
            window[nums[i]] += 1

        res.append(max(window))

        for r in range(k, len(nums)):

            window[nums[r]] += 1
            window[nums[l]] -= 1

            if window[nums[l]] == 0:
                window.pop(nums[l])

            l += 1
            res.append(max(window))

        return res




        