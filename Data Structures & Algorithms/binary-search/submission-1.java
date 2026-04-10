class Solution {
    public int search1(int[] nums, int target) {
        int n = nums.length;
        int l = 0, r = n - 1;
        while(l <= r){
            int mid = l + (r - l)/2;
            if(nums[mid] == target) return mid;
            else if(nums[mid] < target) l = mid + 1;
            else r = mid - 1;
        }
        return -1;
    }

    public int binary_search(int l, int r, int[] nums, int t){
        if(l > r) return -1;
        int mid = l + (r - l)/2;
        if(nums[mid] == t) return mid;
        return (nums[mid] < t)
            ? binary_search(mid + 1, r, nums, t)
            : binary_search(l, mid - 1, nums, t);
    }
    public int search(int[] nums, int target){
        return binary_search(0, nums.length - 1, nums, target);
    }
}
