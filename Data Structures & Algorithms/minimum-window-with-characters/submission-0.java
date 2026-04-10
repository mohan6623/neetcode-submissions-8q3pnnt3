class Solution {
    public String minWindow(String s, String t) {
        
        Map<Character, Integer> count = new HashMap<>();
        Map<Character, Integer> window = new HashMap<>();

        for(char c : t.toCharArray()){
            count.put(c, count.getOrDefault(c, 0) + 1);
        }

        int have = 0, need = count.size();
        int[] res = {-1, -1};
        int resLen = Integer.MAX_VALUE;
        int l = 0;
        for(int r = 0; r < s.length(); r++){
            char ch = s.charAt(r);
            window.put(ch, window.getOrDefault(ch, 0) + 1);

            if(count.containsKey(ch) && count.get(ch).equals(window.get(ch))){
                have++;
            }

            while(have == need){
                if((r - l + 1) < resLen){
                    resLen = r - l + 1;
                    res[0] = l;
                    res[1] = r;
                }
                char lc = s.charAt(l);
                window.merge(lc, -1, Integer::sum);
                if(count.containsKey(lc) && window.get(lc) < count.get(lc)){
                    have--;
                }
                l++;
            }
        }
        return resLen != Integer.MAX_VALUE ? s.substring(res[0], res[1]+1) : "";
    }
}
