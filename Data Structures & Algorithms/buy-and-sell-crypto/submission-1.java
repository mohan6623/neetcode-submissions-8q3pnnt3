class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length ,res = 0;
        int low = prices[0];
        for(int i = 1; i < n; i++){
            int profit = prices[i] - low;
            res = Math.max(res, profit);
            low = prices[i] < low ? prices[i] : low;
        }
        return res;
    }
}
