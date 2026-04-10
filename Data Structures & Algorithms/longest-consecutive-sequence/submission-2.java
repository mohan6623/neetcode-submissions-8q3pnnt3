class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> unique = new HashSet<>();
        for(int num : nums){
            unique.add(num);
        }
        int res = 0;
        for(int num : unique){
            if(!unique.contains(num-1)){
                int cnt = 1;
                while(unique.contains(num+cnt)){
                    cnt++;
                }
                res = Math.max(res, cnt);
            }

        }
        return res;
    }
}
