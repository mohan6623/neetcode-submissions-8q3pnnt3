class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        int l = 0, r = n - 1;
        while(l < r){
            while((l < r) && !isAlphaNum(s.charAt(l))){
                l++;
            }
            while((l < r) && !isAlphaNum(s.charAt(r))){
                r--;
            }
            System.out.println(s.charAt(l) + " "+ s.charAt(r));
            if(toLower(s.charAt(l)) != toLower(s.charAt(r))){
                return false;
            }
            l++;
            r--;
        }
        return true;
    }

    private boolean isAlphaNum(char s){
        return ((s >= 'a' && s <= 'z') ||
                (s >= 'A' && s <= 'Z') ||
                (s >= '0' && s <= '9'));
    }

    private char toLower(char c){
        return (c >= 'A' && c <= 'Z') 
                ? (char)(c + ('a' - 'A')) 
                : c;
    }
}
