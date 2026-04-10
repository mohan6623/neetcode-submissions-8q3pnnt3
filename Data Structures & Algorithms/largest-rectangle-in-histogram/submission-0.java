class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Deque<Integer> stack = new ArrayDeque<>();
        int res = 0;
        for(int i = 0; i <= n; i++){
            int el = (i == n) ? 0 : heights[i]; 
            while(!stack.isEmpty() && el < heights[stack.peek()]){
                int height = heights[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                res = Math.max(res, height * width);
            }

            stack.push(i);
        }
        return res;
    }
}
