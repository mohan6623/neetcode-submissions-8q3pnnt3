class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[n - k + 1];
        Deque<Integer> dq = new ArrayDeque<>();
        int l = 0;
        for(int i = 0; i < n; i++){
            while(!dq.isEmpty() && nums[dq.peekLast()] < nums[i]){
                dq.pollLast();
            }
            dq.offerLast(i);

            if(l > dq.peekFirst()){
                dq.pollFirst();
            }

            if((i + 1) >= k ){
                res[l++] = nums[dq.peekFirst()];
            }
        }
        return res;
    }
}
