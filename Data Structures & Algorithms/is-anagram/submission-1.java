class Solution {
    public boolean isAnagram(String s, String t) {
        // If unequal lengths, return false
        if (s.length() != t.length()) {
            return false;
        }

        s = s.toLowerCase();
        t = t.toLowerCase();
        int[] charArray = new int[26];

        // 1. Iterate on String #1 and String #2 and update int array
        for (int i = 0; i < s.length(); i++) {
            int indexValA = s.charAt(i) - 'a'; 
            int indexValB = t.charAt(i) - 'a'; 
            charArray[indexValA] = ++charArray[indexValA];
            charArray[indexValB] = --charArray[indexValB];
        }

        // Check for any non-zero value in hashmap
        for (Integer i : charArray) {
            if (i != 0) {
                return false;
            }
        }

        return true;
    }
}
