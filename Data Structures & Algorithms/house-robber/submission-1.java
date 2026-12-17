class Solution {
    public int rob(int[] nums) {
        if (nums.length == 1) {
            return nums[0];
        }

        if (nums.length == 2) {
            return Math.max(nums[0], nums[1]);
        }

        // Approach:
        // f(i) = max(f(i - 1), nums[i] + f(i-2))

        int maxVal = 0;
        int[] memo = new int[nums.length];
        memo[0] = nums[0];
        memo[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < nums.length; i++) {
            memo[i] = Math.max(memo[i-1], nums[i] + memo[i-2]);
        }

        for (int k = 0; k < memo.length; k++) {
            if (memo[k] > maxVal) {
                maxVal = memo[k];
            }
        }

        return maxVal;
    }
}
