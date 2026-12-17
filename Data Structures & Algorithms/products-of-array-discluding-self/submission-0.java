class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];
        int product = 1;
        int numZeros = 0;

        // Find total product, or number of zeros
        for (int num : nums) {
            if (num == 0) {
                numZeros++;
            } else {
                product *= num;
            }
        }

        // If multiple zeros, return zero result
        if (numZeros > 1) {
            return new int[nums.length];
        }

        // Prepare result list via division
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                result[i] = product;
            } else if (numZeros == 1) {
                result[i] = 0;
            } else {
                result[i] = product / nums[i];
            }
        }

        return result;
    }
}  
