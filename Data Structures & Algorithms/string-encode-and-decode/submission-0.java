class Solution {

    public String encode(List<String> strs) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < strs.size(); i++) {
            result.append(strs.get(i).length())
                  .append("#")
                  .append(strs.get(i));
        }

        return result.toString();
    }

    public List<String> decode(String str) {
        char[] strArray = str.toCharArray();
        List<String> result = new ArrayList<>();
        final String delimiter = "#";

        int i = 0;
        while (i < str.length()) {
            int delimPos = str.indexOf(delimiter, i);

            String lenStr = str.substring(i, delimPos);
            Integer len = Integer.parseInt(lenStr);

            String word = str.substring(delimPos + 1, delimPos + 1 + len);
            result.add(word);

            i = delimPos + len + 1;
        }

        return result;
    }
}
