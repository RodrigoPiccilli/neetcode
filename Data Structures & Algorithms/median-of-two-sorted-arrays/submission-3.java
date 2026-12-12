class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        
        if(nums2.length < nums1.length) {
            int[] temp = nums1;
            nums1 = nums2;
            nums2 = temp;
        }

        int total = nums1.length + nums2.length;

        int half = total / 2;

        int l = 0;
        int r = nums1.length;

        while (l <= r) {

            int sizeA = (l + r) / 2;
            int sizeB = half - sizeA;

            int leftA = (sizeA > 0) ? nums1[sizeA - 1] : Integer.MIN_VALUE;
            int rightA = (sizeA < nums1.length) ? nums1[sizeA] : Integer.MAX_VALUE;
            
            int leftB = (sizeB > 0) ? nums2[sizeB - 1] : Integer.MIN_VALUE;
            int rightB = (sizeB < nums2.length) ? nums2[sizeB] : Integer.MAX_VALUE;

            if(leftA <= rightB && leftB <= rightA) {

                if (total % 2 != 0) {
                    return Math.min(rightA, rightB);
                }
                return (Math.max(leftA, leftB) + Math.min(rightA, rightB)) / 2.0;

            } else if(leftB > rightA) {
                l = sizeA + 1;
            } else {
                r = sizeA - 1;
            }
        }

        return -1;

    }
}
