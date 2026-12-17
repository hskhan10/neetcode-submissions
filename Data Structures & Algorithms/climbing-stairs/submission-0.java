class Solution {

    public int climbStairs(int n) {
        int[] seen = new int[n+1];
        return(climb(n, seen));
    }

    public int climb(int n, int[] seen) {
        if (n == 1) {
            seen[n] = 1;
            return 1;
        }    
        if (n == 2) {
            seen[n] = 2;
            return 2;
        }
        if (n <= 0) {
            return 0;
        }

        int resultLeft = 0;
        if (seen[n-1] != 0) {
            resultLeft = seen[n-1];
        } else {
            resultLeft = climb(n-1, seen);
        }

        int resultRight = 0;
        if (seen[n-2] != 0) {
            resultRight = seen[n-2];
        } else {
            resultRight = climb(n-2, seen);
        }

        int finalResult = resultLeft + resultRight;
        seen[n] = finalResult;
        return finalResult;
    }

}
