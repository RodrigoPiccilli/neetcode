class Solution {
    public int[] twoSum(int[] numbers, int target) {
        
        int l = 0;
        int r = numbers.length - 1;

        while(l < r) {

            int total = numbers[l] + numbers[r];

            if (target == total) {
                int[] res = new int[]{l + 1, r + 1};
                return res;
            } else if(target < total) {
                r--;
            } else {
                l++;
            }

        }

        return new int[2];

    }
}
