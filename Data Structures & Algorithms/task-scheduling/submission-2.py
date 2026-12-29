class Solution:
    def leastInterval(self, tasks: List[str], n: int) -> int:

        time = 0

        counts = defaultdict(int)

        for letter in tasks:
            counts[letter] += 1

        pq = [val for val in counts.values()]

        heapq.heapify_max(pq)

        q = deque()

        while pq or q:

            time += 1

            if pq:
                count = heapq.heappop_max(pq) - 1
                if count > 0:
                    q.append((count, time + n))
            else:
                time = q[0][1]

            if q and time == q[0][1]:
                count, expire = q.popleft()
                heapq.heappush_max(pq, count)


        return time