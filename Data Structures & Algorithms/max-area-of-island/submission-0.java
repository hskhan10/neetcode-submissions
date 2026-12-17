class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        if (grid.length == 0) {
            return 0;
        }

        int maxCount = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                int tempCount = count(grid, i, j);
                if (tempCount > maxCount) {
                    maxCount = tempCount;
                }
            }
        }

        return maxCount;
    }

    public int count(int[][] grid, int x, int y) {
        if (!isValidIndex(grid, x, y)) {
            return 0;
        }

        // Base condition
        if (grid[x][y] == 0) {
            return 0;
        }

        // Mark visited
        grid[x][y] = 0;

        // Set count to 1
        int count = 1;

        // Recurse
        int dfsCount = count(grid, x + 1, y) 
                        + count(grid, x - 1, y)
                        + count(grid, x, y + 1)
                        + count(grid, x, y - 1);

        return count + dfsCount;
    }

    public boolean isValidIndex(int[][] grid, int x, int y) {
        if (x < 0 || y < 0) {
            return false;
        }
        if (x >= grid.length || y >= grid[0].length) {
            return false;
        }

        return true;
    }
}
