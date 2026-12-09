class Solution:
    def dailyTemperatures(self, temperatures: List[int]) -> List[int]:
        
        # Monotonic Stack
        stack = []

        res = [0] * len(temperatures)

        for i, t in enumerate(temperatures):

            while stack and temperatures[stack[-1]] < t:
                idx = stack.pop()
                res[idx] = i - idx

            stack.append(i)

        return res


