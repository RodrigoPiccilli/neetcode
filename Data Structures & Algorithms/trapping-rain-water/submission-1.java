class Solution {
    public int trap(int[] height) {

        if(height.length < 3) {
            return 0;
        }
        
        int l = 0;
        int r = height.length - 1;

        int maxLeft = 0;
        int maxRight = 0;

        int res = 0;

        while(l < r) {

            if(height[l] < height[r]) {
                maxLeft = Math.max(height[l], maxLeft);
                res += maxLeft - height[l];
                l++;
            } else {
                maxRight = Math.max(height[r], maxRight);
                res += maxRight - height[r];
                r--;
            }

        }

        return res;



    }
}
