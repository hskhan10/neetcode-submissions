class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int index = 0; index < nums.length; index++) {
            map.put(nums[index], index);
        }

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                int mapIndex = map.get(complement);
                if (mapIndex > i) {
                    return new int[] {i, mapIndex};
                } else if (mapIndex < i) {
                    return new int[] {mapIndex, i};
                }
            }
        }

        return new int[] {0, 0};
    }
}
