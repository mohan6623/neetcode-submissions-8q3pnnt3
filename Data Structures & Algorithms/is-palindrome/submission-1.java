class Solution {
    public boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while(l < r){
            while(l < r && !isAlphaNum(s.charAt(l))) l++;
            while(r > l && !isAlphaNum(s.charAt(r))) r--;
            if(lower(s.charAt(l)) != lower(s.charAt(r))) return false;
            l++;
            r--;
        }
        return true;
    }

    private boolean isAlphaNum(char c){
        return ((c >= 'A' && c <= 'Z') ||
                (c >= 'a' && c <= 'z') ||
                (c >= '0' && c <= '9'));
    }
    private char lower(char c){
        if(c >= 'A' && c <= 'Z'){
            return (char)(c + ('a' - 'A'));
        }
        return c;
    }
}
