class Solution:
    def characterReplacement(self, s: str, k: int) -> int:
        res: int = 0
        maxf: int = 0
        freq = {}
        l: int = 0
        for r in range(len(s)):
            freq[s[r]] = freq.get(s[r], 0) + 1
            maxf = max(maxf, freq[s[r]])

            while (r - l + 1) - maxf > k:
                freq[s[l]] = freq.get(s[l], 0) - 1
                l += 1
            
            res = max(res, r - l + 1)
        return res