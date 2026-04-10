class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        
        res : int = 0
        buy : int = prices[0]

        for i in range(1, len(prices)):
            if buy < prices[i]:
                res = max(prices[i] - buy, res)
            else:
                buy = prices[i]
        
        return res