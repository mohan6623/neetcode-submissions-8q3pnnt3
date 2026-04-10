class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int[] prefixSum = new int[n];
        int[] suffixSum = new int[n];
        int waterTraped = 0;
        prefixSum[0] = 0;
        int tempMax = 0;
        for(int i = 0; i < n; i++){
            tempMax = height[i] > tempMax ? height[i] : tempMax;
            prefixSum[i] = tempMax;
        }
        suffixSum[n-1] = 0;
        tempMax = 0;
        for(int i = n - 1; i >=0; i--){
            tempMax = height[i] > tempMax ? height[i] : tempMax;
            suffixSum[i] = tempMax;
        }
        for(int num : prefixSum) System.out.print(num + " ");
        System.out.println();
        for(int num : suffixSum) System.out.print(num + " ");
        System.out.println();
        for(int i = 0; i < n; i++){
            waterTraped += Math.min(prefixSum[i],suffixSum[i]) - height[i];
        }
        return waterTraped;
    }
}
