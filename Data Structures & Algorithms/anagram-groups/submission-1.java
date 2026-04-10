class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> ano = new HashMap<>();
        for(String str : strs){
            String s = sortS(str);
            ano.computeIfAbsent(s, k -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(ano.values());
    }

    private String sortS(String s){
        char[] charArray = s.toCharArray();
        Arrays.sort(charArray);
        return new String(charArray);
    }
}
