class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        
        # Hashmap with KEY = Value, VAL = Index
        val_to_idx = {}

        for i, val in enumerate(nums):

            diff = target - val

            if diff in val_to_idx:
                return [val_to_idx[diff], i]

            val_to_idx[val] = i

        
        return []