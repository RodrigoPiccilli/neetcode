class Solution {
    public int search(int[] nums, int target) {

        int l = 0;
        int r = nums.length - 1;

        while(l < r) {

            int mid = l + (r - l) / 2;

            if(nums[mid] > nums[r]) {
                l = mid + 1;
            } else {
                r = mid;
            }

        }

        int idx = binarySearchHelper(0, l - 1, nums, target);
        return idx != -1 ? idx : binarySearchHelper(l, nums.length - 1, nums, target);
        
    }

    private int binarySearchHelper(int l, int r, int[] nums, int target) {

        while(l <= r) {

            int mid = l + (r - l) / 2;

            if(nums[mid] == target) {
                return mid;
            } else if(nums[mid] < target) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }

        }

        return -1;

    }
}
