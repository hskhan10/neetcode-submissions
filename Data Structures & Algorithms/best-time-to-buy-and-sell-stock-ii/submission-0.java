class Solution {
    public int maxProfit(int[] prices) {
        int left = 0;

        // Hunch: As soon as you get a profit, claim it (greedily) and slide window forward to repeat until you hit the end.
        // Intuition behind it: Even if you sell immediately you've local maximum in that window. keep adding local maximums to reach a global maximum.
        // Invariant: left = low, right = any value higher than cur left.

        int maxProfit = 0;

        for (int right = 1; right < prices.length; right++) {

            // Invariant
            if (prices[left] < prices[right]) {
                // accumulate
                maxProfit += prices[right] - prices[left];
                left = right;
                continue;
            } 

            left++;
        }

        return maxProfit;
    }
}