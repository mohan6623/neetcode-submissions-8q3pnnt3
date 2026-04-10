class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        List<Integer>[] bucket = new List[n+1];
        int[] res = new int[k];
        Map<Integer, Integer> fq = new HashMap<>();
        for(int num : nums){
            fq.put(num, fq.getOrDefault(num, 0) + 1);
        }

        for(int key : fq.keySet()){
            int index = fq.get(key);
            if(bucket[index] == null){
                bucket[index] = new ArrayList<>();
            }
            bucket[index].add(key);
        }

        // for(int num : bucket){
        // System.out.print(num + " ");
        // }
        int index = 0;
        for(int i = bucket.length - 1; i >= 0 && index < k; i--){
            if(bucket[i] != null){
                for(int num : bucket[i]){
                    res[index++] = num;
                    if(k == 0) return res;
                }
            } 
        }

        
        return res;

    }
}
