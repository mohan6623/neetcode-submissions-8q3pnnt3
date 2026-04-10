class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        // if(nums.length < target) return 0;
        int res = Integer.MAX_VALUE;
        int n = nums.length, l = 0, tempSum = 0;
        for(int r = 0; r < n; r++){
            tempSum += nums[r];
            while(tempSum >= target){
                res = (r - l + 1) < res ? (r - l + 1) : res;
                tempSum -= nums[l++];
            } 
        }
        return res != Integer.MAX_VALUE ? res : 0;
    }
}