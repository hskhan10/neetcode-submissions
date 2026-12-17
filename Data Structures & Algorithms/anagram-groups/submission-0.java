class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        List<List<String>> list = new ArrayList<>(); 

        for (String str: strs) {
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String sortedStr = new String(charArray);
            
            if (map.containsKey(sortedStr)) {
                List<String> hashedList = map.get(sortedStr);
                hashedList.add(str);
                map.put(sortedStr, hashedList);
            } else {
                List<String> newSubList = new ArrayList<>();  // Create empty mutable list
                newSubList.add(str); 
                map.put(sortedStr, newSubList);
            }
        }

        for (List<String> subList : map.values()) {
            list.add(subList);
        }

        return list;
    }
}
