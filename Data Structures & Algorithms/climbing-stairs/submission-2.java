class Solution {
    // Bottom up DP
    public int climbStairs(int n) {
        if (n < 2) {
            return n;
        }
        int[] seen = new int[n+1];
        seen[1] = 1;
        seen[2] = 2;
        for (int i = 3; i <= n; i++) {
            seen[i] = seen[i-1] + seen[i-2];
        }

        return seen[n];
    }
}
