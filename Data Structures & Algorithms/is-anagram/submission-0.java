class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> map = new HashMap<>();

        // If unequal lengths, return false
        if (s.length() != t.length()) {
            return false;
        }

        // 1. Iterate on String #1 and update hashmap, addition
        for (int i = 0; i < s.length(); i++) {
            Integer existingVal = map.get(s.charAt(i)); 
            if (existingVal != null) {
                existingVal += 1;
                map.put(s.charAt(i), existingVal);
            } else {
                map.put(s.charAt(i), 1);
            }
        }

        // 2. Iterate on String #2 and update hashmap, removal
        for (int j = 0; j < t.length(); j++) {
            Integer existingVal = map.get(t.charAt(j));
            if (existingVal == null) {
                return false;
            } 
            existingVal -= 1;
            map.put(t.charAt(j), existingVal);
        }

        // Check for any non-zero value in hashmap
        for (Integer i : map.values()) {
            if (i != 0) {
                return false;
            }
        }

        return true;
    }
}
