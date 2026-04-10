class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        track = {}

        for i in range(len(nums)):
            rem = target - nums[i]
            if rem in track:
                return [track[rem]+1, i+1]
            track[nums[i]] = i
        
        return False