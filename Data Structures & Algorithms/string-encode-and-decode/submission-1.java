class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String s : strs){
            sb.append(s).append("~");
        }
        // sb.deleteCharAt(sb.length() -1);
        System.out.println(sb);
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for(char c : str.toCharArray()){
            if(c == '~'){
                res.add(sb.toString());
                sb.setLength(0);
            }
            else{
                sb.append(c);
            }
            
        }

        return res;
    }
    
}
