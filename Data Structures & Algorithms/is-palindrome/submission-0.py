class Solution:
    def isPalindrome(self, s: str) -> bool:
        l, r = 0, len(s) -1
        while(l < r):
            while(l < r and not self.isAlpaNum(s[l])):
                l+=1
            while(l < r and not self.isAlpaNum(s[r])):
                r-=1
            if(self.lower(s[l]) != self.lower(s[r])):
                return False
            l+=1
            r-=1
        return True
    
    def isAlpaNum(self, el):
        return (ord('A') <= ord(el) <= ord('Z') or
                ord('a') <= ord(el) <= ord('z') or
                ord('0') <= ord(el) <= ord('9'))
    
    def lower(self, el):
        if('A' <= el <= 'Z'):
            return chr(ord(el) + ord('a') - ord('A'))
        else:
            return el


    
        