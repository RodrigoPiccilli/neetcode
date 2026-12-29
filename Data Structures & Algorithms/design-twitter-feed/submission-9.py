class Twitter:

    def __init__(self):
        self.followMap = defaultdict(set)
        self.posts = defaultdict(list)
        self.time = 0
        
    def postTweet(self, userId: int, tweetId: int) -> None:
        self.posts[userId].append((self.time, tweetId))

        self.time += 1
        

    def getNewsFeed(self, userId: int) -> List[int]:

        res = []

        maxHeap = []

        follows = self.followMap[userId]
        follows.add(userId)

        for follow in follows:

            posts = self.posts[follow]

            if not posts:
                continue

            idx = len(posts) - 1
            time, post = posts[idx]

            heapq.heappush_max(maxHeap, (time, follow, post, idx - 1))

        while len(res) < 10 and maxHeap:

            time, follow, post, idx = heapq.heappop_max(maxHeap)

            res.append(post)

            if idx < 0:
                continue

            posts = self.posts[follow]

            time, post = posts[idx]

            heapq.heappush_max(maxHeap, (time, follow, post, idx - 1))

        return res
        

    def follow(self, followerId: int, followeeId: int) -> None:

        if followerId == followeeId:
            return

        self.followMap[followerId].add(followeeId)

    def unfollow(self, followerId: int, followeeId: int) -> None:

        if followerId == followeeId:
            return

        self.followMap[followerId].discard(followeeId)
        
