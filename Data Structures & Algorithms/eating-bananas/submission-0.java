class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        int l = 1, r = 0;
        for(int bananas : piles){
            r = bananas > r ? bananas : r;
        }
        int res = r;
        while(l <= r){
            int mid  = l + (r - l)/2;
            int hours = 0;
            for(int bananas : piles){
                hours += (int)Math.ceil((double)bananas/mid);
            }
            if(hours > h){
                l = mid + 1;
            }
            else{
                res = mid;
                r = mid - 1;
            }
        }
        return res;
    }
}
