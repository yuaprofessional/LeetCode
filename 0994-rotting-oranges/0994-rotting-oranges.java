class Solution {

    public int orangesRotting(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> q = new LinkedList<>();

        int fresh = 0;
        int time = 0;

        // Step 1: Add all rotten oranges to queue
        // Count all fresh oranges

        for(int i = 0; i < m; i++) {

            for(int j = 0; j < n; j++) {

                if(grid[i][j] == 2) {
                    q.add(new int[]{i, j});
                }

                else if(grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        // Step 2: Four directions

        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        // Step 3: BFS

        while(!q.isEmpty() && fresh > 0) {

            int size = q.size();

            for(int i = 0; i < size; i++) {

                int[] curr = q.remove();

                int row = curr[0];
                int col = curr[1];

                for(int[] dir : directions) {

                    int newRow = row + dir[0];
                    int newCol = col + dir[1];

                    // Check boundaries and fresh orange

                    if(newRow >= 0 && newCol >= 0 &&
                       newRow < m && newCol < n &&
                       grid[newRow][newCol] == 1) {

                        grid[newRow][newCol] = 2;

                        fresh--;

                        q.add(new int[]{newRow, newCol});
                    }
                }
            }

            time++;
        }

        // Step 4: Check remaining fresh oranges

        if(fresh > 0) {
            return -1;
        }

        return time;
    }
}