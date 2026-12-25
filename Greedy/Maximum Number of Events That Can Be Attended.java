//LeetCode 1353. Maximum Number of Events That Can Be Attended
/*Approach: Greedy + Priority Queue (Min Heap)
1. Sort events by their starting day.
2. Iterate through days starting from day 1.
3. Add all events whose starting day is less than or equal to the current day into the priority queue.
4. Remove events whose ending day is less than the current day (already expired).
5. Attend the event with the earliest ending day (greedy choice).
6. Increment the answer and move to the next day.
7. Continue until all events are processed and the priority queue is empty.
- Time Complexity: \(O(n \log n)\) — Sorting and priority queue operations.
- Space Complexity: \(O(n)\) — Priority queue stores event ending days.
*/
class Solution {
    public int maxEvents(int[][] events) {
        Arrays.sort(events, (a, b) -> a[0] - b[0]);

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        int day = 1;
        int i = 0;
        int count = 0;

        while (i < events.length || !pq.isEmpty()) {

            if (pq.isEmpty()) {
                day = Math.max(day, events[i][0]);
            }

            while (i < events.length && events[i][0] <= day) {
                pq.offer(events[i][1]);
                i++;
            }

            while (!pq.isEmpty() && pq.peek() < day) {
                pq.poll();
            }

            if (!pq.isEmpty()) {
                pq.poll();
                count++;
                day++;
            }
        }

        return count;
    }
}
