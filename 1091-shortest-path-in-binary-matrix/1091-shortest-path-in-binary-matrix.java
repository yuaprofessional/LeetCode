
import java.util.Queue;
import java.util.LinkedList;

class Solution {

    public int shortestPathBinaryMatrix(int[][] grid) {

        int n = grid.length;

        // Step 1: Check starting and ending cells

        if (grid[0][0] == 1 || grid[n - 1][n - 1] == 1) {
            return -1;
        }

        // Step 2: Create visited array

        boolean[][] visited = new boolean[n][n];

        // Step 3: Create queue

        Queue<int[]> queue = new LinkedList<>();

        // Store row, column and distance

        queue.add(new int[]{0, 0, 1});

        visited[0][0] = true;

        // Step 4: Eight possible directions

        int[] rowDirection = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] colDirection = {-1, 0, 1, -1, 1, -1, 0, 1};

        // Step 5: BFS

        while (!queue.isEmpty()) {

            int[] current = queue.poll();

            int row = current[0];
            int col = current[1];
            int distance = current[2];

            // Check whether destination is reached

            if (row == n - 1 && col == n - 1) {
                return distance;
            }

            // Explore all eight directions

            int d = 0;

            while (d < 8) {

                int newRow = row + rowDirection[d];
                int newCol = col + colDirection[d];

                // Check boundaries

                if (newRow >= 0 && newRow < n &&
                    newCol >= 0 && newCol < n) {

                    // Check whether cell is open and unvisited

                    if (grid[newRow][newCol] == 0 &&
                        !visited[newRow][newCol]) {

                        visited[newRow][newCol] = true;

                        queue.add(new int[]{
                            newRow,
                            newCol,
                            distance + 1
                        });
                    }
                }

                d++;
            }
        }

        // No valid path found

        return -1;
    }
}
