class Solution {

    class Pair implements Comparable<Pair> {
        
        private int[] point;
        private double dist;

        public Pair(int[] point, double dist) {
            this.point = point;
            this.dist = dist;
        }

        public int compareTo(Pair other) {

            return Double.compare(dist, other.dist);

        }

    }

    public int[][] kClosest(int[][] points, int k) {

        PriorityQueue<Pair> pq = new PriorityQueue<>();

        for(int[] point : points) {
            pq.offer(new Pair(point, dist(point)));
        }

        int[][] res = new int[k][2];

        while(k > 0) {
            res[k - 1] = pq.poll().point;
            k--; 
        }

        return res;
        
    }

    private double dist(int[] point) {
        return Math.sqrt(Math.pow(point[0], 2) + Math.pow(point[1], 2));
    }
}
