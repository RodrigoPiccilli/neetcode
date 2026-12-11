class Solution:
    def maxProfit(self, prices: List[int]) -> int:

        l = r = 0
        profit = 0

        while r < len(prices):

            if prices[l] <= prices[r]:
                profit = max(profit, prices[r] - prices[l])
                r += 1
            else:
                l = r
            
        return profit



        