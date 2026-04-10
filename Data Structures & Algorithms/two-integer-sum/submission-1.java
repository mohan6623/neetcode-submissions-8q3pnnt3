class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> rem = new HashMap<>();
        int n = nums.length;
        for(int i = 0; i < n; i++){
            int need = target-nums[i];
            if(rem.containsKey(need)){
                return new int[]{rem.get(need), i};
            }
            rem.put(nums[i], i);
        }
        return new int[]{};
    }
}
