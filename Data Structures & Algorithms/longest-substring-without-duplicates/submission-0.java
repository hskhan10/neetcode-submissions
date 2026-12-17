class Solution {
    public int lengthOfLongestSubstring(String s) {
        // Some base conditions
        if (s.length() == 0) {
            return 0;
        }
        if (s.length() == 1) {
            return 1;
        }

        HashMap<Character, Integer> charPool = new HashMap<>();

        // General algo
        // init L and R pointers
        // init len = 1;
        // init maxLen = 1;
        // starting expanding R, 
        // decisions: 
        // if no hashset collision,
        // -> valid state, add to hashset, R++, len++, if len > maxLen, update maxLen
        
        // if: hashset collision
        // -> invalid state, L++, remove element from hashset, len-- 
        int left = 0;
        int len = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char curChar = s.charAt(right);

            if (charPool.containsKey(curChar)) {
                // Collision - Invalid State
                while (charPool.containsKey(curChar)) {
                    charPool.remove(s.charAt(left));
                    left++;
                }
            }

            // No collision - Valid State
            charPool.put(curChar, right);
            len = right - left + 1;
            if (len > maxLen) {
                maxLen = len;
            }
        }

        return maxLen;
    }

}
