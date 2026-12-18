class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        if(nums1.length > nums2.length) {
            int[] temp = nums1;
            nums1 = nums2;
            nums2 = temp;
        }

        int total = nums1.length + nums2.length;

        int half = total / 2;

        int l = 0;
        int r = nums1.length;

        while(l <= r) {

            int sizeA = l + (r - l) / 2;
            int sizeB = half - sizeA;

            int leftA = (sizeA <= 0) ? Integer.MIN_VALUE : nums1[sizeA - 1];
            int rightA = (sizeA >= nums1.length) ? Integer.MAX_VALUE : nums1[sizeA];
            int leftB = (sizeB <= 0) ? Integer.MIN_VALUE : nums2[sizeB - 1];
            int rightB = (sizeB >= nums2.length) ? Integer.MAX_VALUE : nums2[sizeB];

            if(leftA <= rightB && leftB <= rightA) {

                if(total % 2 == 0) {

                    return (Math.max(leftA, leftB) + Math.min(rightA, rightB)) / 2.0;

                }

               return Math.min(rightA, rightB);


            } else if(leftB > rightA) {
                l = sizeA + 1;
            } else {
                r = sizeA - 1;
            }


        }

        return -1;
        
    }
}
