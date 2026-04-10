class Solution {
    public int maxArea(int[] heights) {
        int res = 0;
        int l = 0, r = heights.length - 1;
        while(l < r){
            int mini;
            if(heights[l] < heights[r]){
                mini = heights[l++];
            }else{
                mini = heights[r--];
            }
            int curWater = (r - l + 1) * mini;
            res = Math.max(res, curWater);

        }
        return res;
    }
}
