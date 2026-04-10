class Solution:
    def isPalindrome(self, s: str) -> bool:
        n = len(s)
        l,r = 0, n-1
        while(l < r):

            while l < r and not self.isChar(s[l]):
                l += 1
            while l < r and not self.isChar(s[r]):
                r -= 1
            
            if not self.isEqual(s[l], s[r]):
                return False
            
            l += 1
            r -= 1
        
        return True

    def isChar(self, s):
        return True if (s >= 'A' and s <= 'Z') or (s >= 'a' and s <= 'z') or (s >= '0' and s <= '9') else False

    def isEqual(self, l, r):
        return (l.lower() == r.lower())