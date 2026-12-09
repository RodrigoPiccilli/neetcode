class Solution:
    def largestRectangleArea(self, heights: List[int]) -> int:

        max_area = 0
        stack = [] # (index, height)

        for i, h in enumerate(heights):

            start = i

            while stack and stack[-1][1] > h:
                s_i, s_h = stack.pop()
                max_area = max(s_h * (i - s_i), max_area)
                start = s_i

            stack.append((start, h))

        while stack:
            s_i, s_h = stack.pop()
            max_area = max(s_h * (len(heights) - s_i), max_area)

        return max_area


        