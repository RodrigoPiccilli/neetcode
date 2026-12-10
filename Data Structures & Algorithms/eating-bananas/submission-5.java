class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int l = 1;
        int r = 0;

        for(int p : piles) {
            r = Integer.max(p, r);
        }

        int res = 0;

        while(l <= r) {

            int k = l + (r - l) / 2;

            System.out.println("Eating: " + k);

            if(doneEating(piles, k, h)) {
                r = k - 1;
                res = k;
            } else {
                l = k + 1;
            }

        }

        return res;

    }

    private boolean doneEating(int[] piles, int k, int h) {

        int totalTime = 0;

        for(int p : piles) {
            totalTime += Math.ceil((double) p / k);
        }

        return totalTime <= h;

    }
}
