class Solution {
    public int numIslands(char[][] grid) {
        int count = 0;

        if (grid.length == 0) {
            return count;
        }

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    explore(grid, i, j);
                }
            }
        }

        return count;
    }

    public void explore(char[][] grid, int x, int y) {
        if (!isValidIndex(grid, x, y)) {
            return;
        }
        
        // If 0 encountered, dont modify
        if (grid[x][y] == '0') {
            return;
        }

        // Else, 
        // 1 encountered, mark as visited and check all neighbors
        // mark visited
        grid[x][y] = '0';

        // visit neighbors
        explore(grid, x + 1, y);
        explore(grid, x - 1, y);
        explore(grid, x, y + 1);
        explore(grid, x, y - 1);
    }

    public boolean isValidIndex(char[][] grid, int x, int y) {
        if (x < 0 || y < 0) {
            return false;
        }
        if (x >= grid.length || y >= grid[0].length) {
            return false;
        }

        return true;
    }
}
