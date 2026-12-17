class Solution {
    public int orangesRotting(int[][] grid) {
        // Pattern: BFS
        Queue<int[]> queue = new ArrayDeque<>();
        int freshFruit = 0;
        int[][] dirs = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        
        // First pass to count all freshFruit, and enqueue rotten fruit
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    freshFruit++;
                } else if (grid[i][j] == 2) {
                    queue.add(new int[]{i, j});
                }
            }
        }

        int minutes = 0;

        // Loop until queue is non-empty
        while (!queue.isEmpty() && freshFruit > 0) {
            int qSize = queue.size(); // Snapshot

            for (int k = 0; k < qSize; k++) {
                int[] cell = queue.poll();
                int x = cell[0];
                int y = cell[1];

                // Check all neighbors
                for (int[] dir : dirs) {
                    int fX = x + dir[0];
                    int fY = y + dir[1];

                    if (!isValidIndex(grid, fX, fY)) {
                        continue;
                    }

                    // If banana
                    if (grid[fX][fY] == 1) {
                        // Add to queue i.e., enque to rot
                        // Mark visited
                        grid[fX][fY] = 2;
                        queue.add(new int[]{fX, fY});
                        freshFruit--;
                    }
                }
            }

            minutes++;
        }

        // Mark
        if (freshFruit > 0) {
            return -1;
        }

        // Evaluate snapshot 
        return minutes;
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
