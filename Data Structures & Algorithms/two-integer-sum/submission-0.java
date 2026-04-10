class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        Map<Integer, Integer> fq = new HashMap<>();
        for(int num = 0; num < n; num++){
            int find = target - nums[num];
            if(fq.containsKey(find)) return new int[]{fq.get(find), num};
            else fq.put(nums[num], num);
        }
        return new int[]{};
    }
}
