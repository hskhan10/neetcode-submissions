class Solution {
    public int characterReplacement(String s, int k) {
        // frequency map
        int[] dict = new int[26];
        int left = 0;
        int maxLen = 0;
        int maxFreq = 0;

        // Count all char frequency
        for (int right = 0; right < s.length(); right++) {
            char curChar = s.charAt(right);
            int index = curChar - 'A';

            // Update char frequency
            dict[index]++;

            // Keep track of maxFreq
            if (dict[index] > maxFreq) {
                maxFreq = dict[index];
            }

            // Check if window is invalid
            // window size - maxFreqCharCount = otherCharCount
            // if otherCharCount > k, reduce window size until it fits k replacements
            while ((right - left + 1) - maxFreq > k) {
                // reduce char frequency
                dict[(s.charAt(left) - 'A')]--;
                // move sliding window forward
                left++;

            }

            // Calculate length
            maxLen = Math.max(maxLen, (right - left + 1));
        }

        return maxLen;
    }
}
