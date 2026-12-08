class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        
        # Start: [1, 2, 4, 6]
        # 1st Pass: [1, 1, 2, 8]
        # 2nd Pass: [48, 24, 12, 8]
        accum = 1

        res = [1] * len(nums)

        
        for i in range(len(nums)):
            res[i] *= accum
            accum *= nums[i]

        accum = 1

        for i in reversed(range(len(nums))):
            res[i] *= accum
            accum *= nums[i]

        return res

