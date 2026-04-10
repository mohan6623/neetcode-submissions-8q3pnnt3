class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> uniqe = new HashSet<>();
        for(int num : nums){
            if(uniqe.contains(num)) return true;
            else{
                uniqe.add(num);
            }
        }
        return false;
    }
}