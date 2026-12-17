class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[0] - b[0]);  
        int[] list = new int[k];

        // Prepares <number, frequency> map - O(n)
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Add to heap - O(n log k)
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int frequency = entry.getValue();

            heap.add(new int[] {frequency, entry.getKey()});

            // [Rule] Only maintain a heap of size K
            if (heap.size() > k) {
                heap.poll();
            }
        }

        // Poll heap for all K numbers - O (k log k)
        for (int i = 0; i < k; i++) {
            list[i] = heap.poll()[1];
        }

        return list;
    }
}
