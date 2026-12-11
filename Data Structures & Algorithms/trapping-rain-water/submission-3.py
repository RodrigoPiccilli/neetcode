class Solution:
    def trap(self, height: List[int]) -> int:

        l = 0
        r = len(height) - 1
        maxLeft = 0
        maxRight = 0

        res = 0

        while l <= r:
            
            if height[l] < height[r]:
                maxLeft = max(height[l], maxLeft)
                res += (maxLeft - height[l])
                l += 1
            else:
                maxRight = max(height[r], maxRight)
                res += (maxRight - height[r])
                r -= 1

        return res
        