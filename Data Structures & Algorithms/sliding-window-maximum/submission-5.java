class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        
        int n = nums.length;

        int[] res = new int[n - k + 1];

        Deque<Integer> d = new LinkedList<>();

        int l = 0;

        for(int r = 0; r < n; r++) {

            if(!d.isEmpty() && d.getFirst() < l) {
                d.removeFirst();
            }

            while(!d.isEmpty() && nums[d.getLast()] < nums[r]) {
                d.removeLast();
            }

            d.addLast(r);
            
            if(r - l + 1 == k) {
                res[l] = nums[d.getFirst()];
                l++;
            }

            
        }

        return res;


    }
}
