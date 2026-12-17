class Solution {
    public int characterReplacement(String s, int k) {
        String str = s.toLowerCase();
        // frequency map
        int[] dict = new int[26];
        int left = 0;
        int maxLen = 0;
        int maxFreq = 0;

        // Count all char frequency
        for (int right = 0; right < str.length(); right++) {
            char curChar = str.charAt(right);
            int index = curChar - 'a';

            // Update char frequency
            dict[index]++;

            // Keep track of maxFreq
            if (dict[index] > maxFreq) {
                maxFreq = dict[index];
            }

            // Check if window is invalid
            while ((right - left + 1) - maxFreq > k) {
                // reduce char frequency
                dict[(str.charAt(left) - 'a')]--;
                // move sliding window forward
                left++;

            }

            // Calculate length
            maxLen = Math.max(maxLen, (right - left + 1));
        }

        return maxLen;
    }
}
