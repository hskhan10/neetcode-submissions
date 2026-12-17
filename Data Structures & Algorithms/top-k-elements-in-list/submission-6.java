class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Prepare frequency map
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }



        // Maintain PQ of size k
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

        // Convert to int[] pairs of frequency: num
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int num = entry.getKey();
            int freq = entry.getValue();

            pq.offer(new int[]{freq, num});
            if (pq.size() > k) {
                pq.poll(); // Remove lowest freq entry
            }
        }

        int[] result = new int[k];
        // Go over k entries in PQ to build result
        for (int i = 0; i < k; i++) {
            result[i] = pq.poll()[1];
        }

        return result;
    }
}
