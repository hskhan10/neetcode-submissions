class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        boolean[] seen = new boolean[n + 1];        // stone numbers 0..n
        Queue<Integer> queue = new ArrayDeque<>();
        // start: what goes on the list, and what do you mark?
        queue.add(0);
        seen[0] = true;

        while (!queue.isEmpty()) {
            int i = queue.poll();                   // current stone
            for (String word : wordDict) {
                // 1. does this word fit at stone i?  (startsWith with an offset)
                if (s.startsWith(word, i)) {
                    int landingStone = i + word.length();
                    if (landingStone == s.length()) {
                        return true;
                    }
                    if (!seen[landingStone]){
                        queue.add(landingStone);
                        seen[landingStone] = true;
                    }
                }
            }
        }

    return false;                                 // list ran out
    }
}
