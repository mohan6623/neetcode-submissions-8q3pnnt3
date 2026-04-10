class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int l = 0, r = n - 1;
        int res = 0;
        while(l < r){
            int h = heights[l] < heights[r] ? heights[l] : heights[r];
            int temp = h * (r - l);
            if(temp > res) res = temp;
            if(heights[l] < heights[r]){
                l++;
            }
            else{
                r--;
            }
        }
        return res;
    }
}
