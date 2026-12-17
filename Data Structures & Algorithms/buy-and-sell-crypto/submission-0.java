class Solution {
    public int maxProfit(int[] prices) {
        // return amt of max profit, can be 0
        // brute force
        // compare all combinations in O(n^2) time and return max profit > 0.
        // optimized
        // e.g., [ 10 , 1 , 5 , 6 , 7 , 1]

        int left = 0;
        int maxProfit = 0;

        for (int right = 1; right < prices.length; right++) {
            // never compare at same index
            if (left == right) {
                continue;
            }

            // calculate current window
            int curProfit = prices[right] - prices[left];

            // if window: found a cheaper buy day
            if (prices[right] < prices[left]) { 
                // decide how to move l and r pointers
                // move directly to right
                left = right;
                continue;
            }

            // if window: valid
            // update maxProfit
            if (curProfit > maxProfit) {
                maxProfit = curProfit;
            }

            // decision to expand left pointer

            // decision to expand right pointer
        }

        return maxProfit;
    }
}
