class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        Deque<Integer> dq = new LinkedList<>();

        int[] res = new int[nums.length - k + 1];

        int l = 0;

        int idx = 0;

        for(int r = 0; r < nums.length; r++) {

            if(!dq.isEmpty() && dq.getFirst() < l) {
                dq.removeFirst();
            }

            while(!dq.isEmpty() && nums[dq.getLast()] <= nums[r]) {
                dq.removeLast();
            }

            dq.addLast(r);

            if(r - l + 1 == k) {
                res[idx++] = nums[dq.getFirst()];
                l++;
            }


        }

        return res;
        
    }
}
