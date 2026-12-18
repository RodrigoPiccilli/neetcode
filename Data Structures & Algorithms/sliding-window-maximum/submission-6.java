class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        
        Deque<Integer> dq = new ArrayDeque<>();
        List<Integer> res = new ArrayList<>();

        int l = 0;

        for(int r = 0; r < nums.length; r++) {

            while(!dq.isEmpty() && nums[r] >= nums[dq.getLast()]) {
                dq.removeLast();
            }

            dq.addLast(r);

            if (!dq.isEmpty() && dq.getFirst() < l) {
                dq.removeFirst();
            }
            
            if (r - l + 1 == k) {
                res.add(nums[dq.getFirst()]);
                l++;
            }

        }

        int[] arr = new int[res.size()];
        for (int i = 0; i < res.size(); i++) {
            arr[i] = res.get(i); 
        }
        return arr;

    }
}
