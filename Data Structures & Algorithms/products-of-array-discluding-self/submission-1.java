class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        res[0] = 1;
        for(int num = 1; num < n; num++){
            res[num] = res[num-1] * nums[num-1];
        }
        int prod = 1;
        for(int num = n - 1; num >= 0; num--){
            res[num] *= prod;
            prod *= nums[num];
        }
        return res;
    }
}  
