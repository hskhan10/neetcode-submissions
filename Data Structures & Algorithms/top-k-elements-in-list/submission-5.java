class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Bucket Sort O(n) version
        HashMap<Integer, Integer> map = new HashMap<>();
        List<Integer>[] freqList = new List[nums.length + 1];
        int[] resultList = new int[k];

        // Build frequency map 
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Iterate over map, populate freqList
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int key = entry.getKey();
            int frequencyCount = entry.getValue();

            if (freqList[frequencyCount] == null) {
                freqList[frequencyCount] = new ArrayList<>();
            }

            freqList[frequencyCount].add(key);
        }

        List<Integer> resultTemp = new ArrayList<>();
        for (int i = freqList.length - 1; i >= 0; i--) {
            if (freqList[i] != null) {
                resultTemp.addAll(freqList[i]);
            }
        }

        for (int i = 0; i < k; i++) {
            resultList[i] = resultTemp.get(i);
        }

        return resultList;
    }
}
