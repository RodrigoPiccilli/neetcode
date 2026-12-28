class Twitter {

    class Post implements Comparable<Post>{

        int timestamp;
        int userId;
        int tweetId;

        public Post(int timestamp, int userId, int tweetId) {
            this.timestamp = timestamp;
            this.userId = userId;
            this.tweetId = tweetId;
        }

        public int compareTo(Post other) {
            return Integer.compare(other.timestamp, this.timestamp);
        }

    }

    Map<Integer, Set<Integer>> follows;

    // [0] -> Timestamp, [1] -> TweetId
    private PriorityQueue<Post> posts;

    private int timestamp;

    public Twitter() {
        this.follows = new HashMap<>();
        this.posts = new PriorityQueue<>();
        this.timestamp = timestamp;
    }
    
    public void postTweet(int userId, int tweetId) {
        posts.offer(new Post(this.timestamp++, userId, tweetId));
    }
    
    public List<Integer> getNewsFeed(int userId) {
        
        PriorityQueue<Post> copy = new PriorityQueue<>(posts);
        List<Integer> res = new ArrayList<>();

        while(res.size() != 10 && !copy.isEmpty()) {

            Post p = copy.poll();

            if((follows.containsKey(userId) && follows.get(userId).contains(p.userId)) || userId == p.userId) {
                res.add(p.tweetId);
            }

        }

        return res;

    }
    
    public void follow(int followerId, int followeeId) {

        if(followerId == followeeId) {
            return;
        }

        if(!follows.containsKey(followerId)) {
            follows.put(followerId, new HashSet<>());
            follows.get(followerId).add(followerId);
        }

        follows.get(followerId).add(followeeId);

        
    }
    
    public void unfollow(int followerId, int followeeId) {

        if(followerId == followeeId) {
            return;
        }

        if(!follows.containsKey(followerId)) {
            follows.put(followerId, new HashSet<>());
            follows.get(followerId).add(followerId);

        }

        follows.get(followerId).remove(followeeId);
        
        
    }
}
