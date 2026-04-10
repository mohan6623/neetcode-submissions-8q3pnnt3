class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        int res = 0;
        int n = s.length(), l = 0;
        for(int r = 0; r < n; r++){
            char c = s.charAt(r);
            map.put(c, map.getOrDefault(c, 0) + 1);
            while((r-l+1) - Collections.max(map.values()) > k){
                map.merge(s.charAt(l), -1, Integer::sum);
                l++;
            }
            res = Math.max(res, r - l + 1);
        }
        return res;
    }
}
