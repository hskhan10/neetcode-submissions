class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        List<List<String>> list = new ArrayList<>(); 

        for (String str: strs) {
            int[] count = new int[26];
            char[] charArray = str.toCharArray();
            for (char c : charArray) {
                count[c - 'a']++;
            }
            String snapshotArray = Arrays.toString(count);
            
            if (map.containsKey(snapshotArray)) {
                List<String> hashedList = map.get(snapshotArray);
                hashedList.add(str);
                map.put(snapshotArray, hashedList);
            } else {
                List<String> newSubList = new ArrayList<>();  // Create empty mutable list
                newSubList.add(str); 
                map.put(snapshotArray, newSubList);
            }
        }

        return new ArrayList<>(map.values());
    }
}
