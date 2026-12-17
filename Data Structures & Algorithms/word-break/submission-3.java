class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        if (s.length() == 0){ return false; }

        Boolean[] seen = new Boolean[s.length()];

        return segment(s, 0, wordDict, seen);
    }

    public boolean segment(String s, int i, List<String> wordDict, Boolean[] seen) {
        // BASE
        if (i == s.length()) {
            return true;
        }

        if (!isValidIndex(s, i)) {
            return false;
        }

        // Not sure if this is redundant?
        if (seen[i] != null) {
            return seen[i];
        }

        // Transition: 
        // Evaluate: Starts with word at index i
        for (String word : wordDict) {
            if (s.startsWith(word, i)) {
                if (segment(s, i + word.length(), wordDict, seen) == true) {
                    seen[i] = true;
                    return true;
                }
            }
        }

        // All words checked, no matches, memo and return false
        seen[i] = false;
        return seen[i];
    }

    public boolean isValidIndex(String s, int index) {
        if (index < 0 || index > s.length()) {
            return false;
        }

        return true;
    }
}
