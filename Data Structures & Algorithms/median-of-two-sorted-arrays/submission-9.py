class Solution:
    def findMedianSortedArrays(self, nums1: List[int], nums2: List[int]) -> float:

        if len(nums2) < len(nums1):
            nums1, nums2 = nums2, nums1


        l = 0
        r = len(nums1)

        total = len(nums1) + len(nums2)

        half = (total + 1) // 2

        while l <= r:

            sizeA = (l + r) // 2
            sizeB = half - sizeA

            leftA = nums1[sizeA - 1] if sizeA > 0 else float('-inf')
            leftB = nums2[sizeB - 1] if sizeB > 0 else float('-inf')
            rightA = nums1[sizeA] if sizeA < len(nums1) else float('inf')
            rightB = nums2[sizeB] if sizeB < len(nums2) else float('inf')

            if leftA <= rightB and leftB <= rightA:

                if total % 2 == 0:

                    return (max(leftA, leftB) + min(rightA, rightB)) / 2

                return max(leftA, leftB)

            elif leftA > rightB:
                r = sizeA - 1
            else:
                l = sizeA + 1



        