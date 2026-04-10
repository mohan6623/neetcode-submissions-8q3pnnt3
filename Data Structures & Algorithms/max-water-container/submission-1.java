class Solution {
    public int maxArea(int[] heights) {
        int res = 0;
        int l = 0, r = heights.length - 1;
        while(l < r){
            int height = Math.min(heights[l], heights[r]);
            res = Math.max(res, height * (r - l));
            if(heights[l] < heights[r]){
                l++;
            }else{
                r--;
            }
        }
        return res;
    }
}
