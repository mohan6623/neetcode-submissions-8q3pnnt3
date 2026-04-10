class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        int[] ps = new int[target];
        Stack<Double> st = new Stack<>();
        int fleet = 0;

        for(int i = 0; i < n; i++){
            ps[position[i]] = speed[i];
        }

        for(int i = target - 1; i >= 0; i--){
            if(ps[i] != 0){
                double deff = (double)(target - i)/ps[i];
                if(st.isEmpty() || deff > st.peek()){
                    fleet++;
                    st.push(deff);
                }
            }
        }
        return fleet;
    }
}
