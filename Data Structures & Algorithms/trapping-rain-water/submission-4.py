class Solution:
    def trap(self, height: List[int]) -> int:

        l = total = maxLeft = maxRight = 0
        r = len(height) - 1

        while l <= r:
            if height[l] < height[r]:
                maxLeft = max(maxLeft, height[l])
                total += (maxLeft - height[l])
                l += 1
            else:
                maxRight = max(maxRight, height[r])
                total += (maxRight - height[r])
                r -= 1
        return total



        
        