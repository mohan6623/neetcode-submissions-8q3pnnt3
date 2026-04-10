class Solution {

    public String encode(List<String> strs) {
        if(strs.size() < 1) return "";
        StringBuilder sb = new StringBuilder();
        for(String s : strs){
            sb.append(s.length()).append("#").append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        StringBuilder sb = new StringBuilder(str);
        int n = sb.length();
        if(n < 1) return Arrays.asList();
        int r = 0;

        // 5#Hello5#World
        while(r < n){
            int l = r;

            while(sb.charAt(r) != '#'){
                r++;
            }
            
            int i = Integer.parseInt(sb.substring(l, r));
            r++;
            res.add(sb.substring(r, r+i));
            r = r + i;
        }

        return res;
    }
}
