
class Solution {

    int MOD = 1000000007;

    long[] dp;
    long[] gap;

    public int numTilings(int n) {

        dp = new long[n + 1];
        gap = new long[n + 1];

        // -1 means not calculated yet
        java.util.Arrays.fill(dp, -1);
        java.util.Arrays.fill(gap, -1);

        return (int) solve(n);
    }

    public long solve(int n) {

        if (n == 0 || n == 1) {
            return 1;
        }

        if (dp[n] != -1) {
            return dp[n];
        }

        long ans = solve(n - 1)
                 + solve(n - 2)
                 + 2 * solveGap(n - 1);

        dp[n] = ans % MOD;

        return dp[n];
    }

    public long solveGap(int n) {

        if (n == 0 || n == 1) {
            return 0;
        }

        if (gap[n] != -1) {
            return gap[n];
        }

        long ans = solveGap(n - 1) + solve(n - 2);

        gap[n] = ans % MOD;

        return gap[n];
    }
}
