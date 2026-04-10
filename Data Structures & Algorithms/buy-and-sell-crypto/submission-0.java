class Solution {
    public int maxProfit(int[] prices) {
        int res = 0;
        int minPrice = Integer.MAX_VALUE;
        for(int price : prices){
            minPrice = price < minPrice ? price : minPrice;
            int deff = price - minPrice;
            res = Math.max(res, deff);
        }
        return res;
    }
}
