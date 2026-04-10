class Solution {
    private String sortString(String s){
        char[] c = s.toCharArray();
        Arrays.sort(c);
        return new String(c);
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();
        for(String s : strs){
            var sortedS = sortString(s);
            map.computeIfAbsent(sortedS, k -> new ArrayList<>()).add(s);
        }
        for(List<String> res : map.values()){
            result.add(res);
        }
        return result;
    }
}
