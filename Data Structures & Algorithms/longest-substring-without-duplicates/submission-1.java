class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int l = 0;
        int res = 0;
        Map<Character, Integer> track = new HashMap<>();
        for(int i = 0; i < n; i++){
            if(track.containsKey(s.charAt(i))){
                l = Math.max(track.get(s.charAt(i)) + 1, l);
            }
            track.put(s.charAt(i), i);
            res = i - l + 1 < res ?  res : i - l + 1;
        }
        return res;
    }
}
