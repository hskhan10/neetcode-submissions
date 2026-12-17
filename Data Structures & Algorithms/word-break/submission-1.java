class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        if (s.length() == 0) {
            return false;
        }

        Boolean[] memo = new Boolean[s.length() + 1];
        return (canBreak(s, wordDict, 0, memo));
    }

    public boolean canBreak(String s, List<String> wordDict, int i, Boolean[] memo) {
        // Base, if empty string, can break!
        if (i == s.length()) {
            return true;
        }

        if (i > s.length()) {
            return false;
        }

        // Check what fits
        // Read memo
        if (memo[i] != null) {
            return memo[i];
        }
        for (String word : wordDict) {
            // If word fits
            if (s.startsWith(word, i)) {

                // Either correct solution
                if (canBreak(s, wordDict, i + word.length(), memo)) {
                    memo[i] = true;
                    return true;
                }
                // Or continue trying.
            }
        }

        // No match
        memo[i] = false;
        return false;
    }
}
