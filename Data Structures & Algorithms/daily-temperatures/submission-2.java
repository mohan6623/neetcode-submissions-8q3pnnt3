class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        Stack<Integer> stack = new Stack<>();
        int[] res = new int[n];
        for(int i = n - 1; i >= 0; i--){
            if(!stack.isEmpty()){
                if(temperatures[i] >= temperatures[stack.peek()]){
                    while(!stack.isEmpty() && temperatures[i] >= temperatures[stack.peek()]){
                        stack.pop();
                    }
                    res[i] = !stack.isEmpty() ? stack.peek() - i : 0;
                    stack.push(i);
                }else{
                    res[i] = stack.peek() - i;
                    stack.push(i);
                }
            }else{
                stack.push(i);
                res[i] = 0;
            }
        }
        return res;
    }
}
