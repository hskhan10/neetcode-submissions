class Solution {
    public int orangesRotting(int[][] grid) {
        if (grid.length == 0) {
            return -1;
        }
        if (grid[0].length == 0) {
            return -1;
        }
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

        Queue<int[]> queue = new ArrayDeque<>();
        int minutes = 0;
        int freshFruit = 0;

        // Minute 0 scan
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    freshFruit++;
                } else if (grid[i][j] == 2) {
                    queue.add(new int[]{i, j});
                }
            }
        }

        if (freshFruit == 0) {
            return 0;
        }

        // Iterate until fruit remains or queue non empty
        while (freshFruit > 0 && !queue.isEmpty()) {
            
            int qSize = queue.size(); // Only process a single 'cycle'
            for (int k = 0; k < qSize; k++) {
                int[] coord = queue.poll();

                // For each neighbor
                for (int[] dir : dirs) {
                    int x = coord[0] + dir[0];
                    int y = coord[1] + dir[1];

                    if (!isValidIndex(grid, x, y)) {
                        continue;
                    }

                    if (grid[x][y] == 1) {
                        // mark 
                        grid[x][y] = 2;
                        // reduce freshFruit
                        freshFruit--;
                        // add to queue
                        queue.add(new int[]{x, y});
                    }
                }
            }

            // Cycle complete, increase minutes
            minutes++; 
        }
        
        return (freshFruit > 0 ? -1 : minutes);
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
