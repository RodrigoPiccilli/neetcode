class Solution:
    def largestRectangleArea(self, heights: List[int]) -> int:

        res = 0

        # [0] -> Height, [1] -> Idx
        stack = []

        for i in range(len(heights)):

            start = i

            while stack and stack[-1][0] > heights[i]:

                height, idx = stack.pop()

                res = max(res, (i - idx) * height)

                start = idx

            stack.append((heights[i], start))

        for height, idx in stack:
            res = max(res, (len(heights) - idx) * height)

        return res
        