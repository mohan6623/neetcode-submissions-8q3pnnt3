class Solution {
    public boolean isAnagram(String s, String t) {
        int n = s.length();
        if(n != t.length()) return false;
        Map<Character, Integer> map = new HashMap<>();
        for(char c : s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for(char c : t.toCharArray()){
            if (!map.containsKey(c) || map.getOrDefault(c, 0) <= 0) return false;
            map.put(c, map.get(c) - 1);
        }

        // for (int value : map.keySet())
        return true;
    }
}
