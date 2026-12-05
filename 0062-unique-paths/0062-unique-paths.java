
class Solution {

    public int uniquePaths(int m, int n) {

        int[][] memo = new int[m][n];

        // Initialize memo with -1

        int i = 0;

        while (i < m) {

            int j = 0;

            while (j < n) {

                memo[i][j] = -1;

                j++;
            }

            i++;
        }

        return solve(0, 0, m, n, memo);
    }

    public int solve(int row, int col, int m, int n, int[][] memo) {

        // Base case 1: Destination reached

        if (row == m - 1 && col == n - 1) {
            return 1;
        }

        // Base case 2: Out of grid

        if (row >= m || col >= n) {
            return 0;
        }

        // Check whether answer is already calculated

        if (memo[row][col] != -1) {
            return memo[row][col];
        }

        // Move right

        int right = solve(row, col + 1, m, n, memo);

        // Move down

        int down = solve(row + 1, col, m, n, memo);

        // Store the answer

        memo[row][col] = right + down;

        return memo[row][col];
    }
}
