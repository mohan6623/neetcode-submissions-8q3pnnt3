class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:

        hashSet = set(nums)
        res = 0
        for i in hashSet:
            if (i - 1) not in hashSet:
                length = 1
                while (i + length) in hashSet:
                    length += 1
                res = max(res, length)
        
        return res