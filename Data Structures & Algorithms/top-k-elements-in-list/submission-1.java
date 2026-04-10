class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frq = new HashMap<>();
        int n = nums.length;
        List<Integer>[] res = new ArrayList[n+1];
        for(int num : nums){
            frq.merge(num, 1, Integer::sum);
        }
        for(int i = 0; i < n+1; i++){
            res[i] = new ArrayList<>();
        }
        frq.forEach((key, value) -> {
            res[value].add(key);
        });
        int[] ans = new int[k]; 
        int index = 0;
        for(int i = n; i >= 0 && index < k; i--){
            for(int num : res[i]){
                ans[index++] = num;
                if(index == k)break;
            }
        }
        return ans;
    }
}
