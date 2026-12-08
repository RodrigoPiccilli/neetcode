class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        Arrays.sort(nums);

        ArrayList<List<Integer>> res = new ArrayList<>();

        for(int i = 0; i < nums.length - 2; i++) {

            if(nums[i] > 0) break;

            if(i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int target = nums[i] * -1;

            int l = i + 1;
            int r = nums.length - 1;

            while(l < r) {

                int total = nums[l] + nums[r];

                if(total > target) {
                    r--;
                } else {
                    if(total == target) {
                        List<Integer> triple = new ArrayList<>(Arrays.asList(nums[i], nums[l], nums[r]));
                        res.add(triple);
                    }

                    l++;

                    while(l < nums.length && nums[l - 1] == nums[l]) {
                        l++;
                    }
                }
            }

        }

        return res;


    }
}
