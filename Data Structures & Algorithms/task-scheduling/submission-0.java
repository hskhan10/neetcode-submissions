class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] charFreq = new int[26];

        // Build char frequency array
        for (char task : tasks) {
            charFreq[task - 'A']++;
        }

        // Maintain *max* heap to track most frequent char [ACTIVE BOX]
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);

        // Maintain queue of (remainingFrequency, timeWhenAvailable) to process cooldown [PENALTY BOX]
        Queue<int[]> q = new ArrayDeque<>();

        int time = 0;

        // Iterate over elements of charFreq to insert in heap
        for (int i = 0; i < charFreq.length; i++) {
            int curCharFreq = charFreq[i];
            if (curCharFreq > 0) {
                // Push to heap
                pq.offer(curCharFreq);
            }
        }

        // Now process time
        while (!pq.isEmpty() || !q.isEmpty()) {
            time++;

            // Check cooldown queue i.e., process PENALTY BOX
            if (!q.isEmpty() && q.peek()[1] <= time) {
                pq.offer(q.poll()[0]);
            }

            // Pick next available task from ACTIVE ROOM
            if (!pq.isEmpty()) {
                int freq = pq.poll();
                freq--;
                if (freq > 0) {
                    q.offer(new int[]{freq, time + n + 1});
                }
            }
        }

        return time;
    }
}
