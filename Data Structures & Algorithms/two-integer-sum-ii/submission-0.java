class Solution {
    public int[] twoSum(int[] num, int target) {
        // Cannot use the same element twice
        // Must be in place
        // Array is sorted
        // Numbers can be negative

        int left = 0;
        int right = num.length - 1;
        int[] result = new int[2];

        // under what condition should evaluation stop?
        // condition: num[left] + num[right] = target

        while (left < right) {
            int valL = num[left];
            int valR = num[right];
            int sum = valL + valR;
            // If condition met
            if (sum == target)  {
                result[0] = left + 1;
                result[1] = right + 1;
                return result;
            }

            // If sum > target, 
            // then going right-- to find smaller number
            if (sum > target) {
                right--;
                continue;
                // if sum < target
            } else if (sum < target) {
                left++;
                continue;
            }
        }

        return result;
    }
}
