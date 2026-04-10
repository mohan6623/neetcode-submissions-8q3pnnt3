class Solution {
    public boolean isAnagram(String s, String t) {
        int n = s.length();
        if(n != t.length()) return false;
        Map<Character, Integer> map = new HashMap<>();
        for(char ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for(char ch : t.toCharArray()){
            if(!map.containsKey(ch)) return false;
            map.merge(ch, -1, Integer::sum);
            if(map.get(ch) == 0){
                map.remove(ch);
            }
        }
        return true;
    }
}
