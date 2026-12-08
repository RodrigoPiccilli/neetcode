class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        
        nums_set = set(nums)

        max_val = 0

        for num in nums_set:

            if num - 1 in nums_set:
                continue

            count = 0

            while num + count in nums_set:
                count += 1

            max_val = max(max_val, count)

        return max_val

