class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        map: dict = {}
        res: int = 0
        l: int = 0
        if len(s) == 0: return 0
        for r in range(len(s)):
            if s[r] in map and map[s[r]] >= l:
                l = map[s[r]] + 1
                map[s[r]] = r
                
            else:
                map[s[r]] = r
            res = max(res, r - l + 1)    
        return res
