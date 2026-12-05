
class Solution {
    public int numTilings(int n) {

        int MOD = 1000000007;

        long[] dp = new long[n + 1];
        long[] gap = new long[n + 1];

        dp[0] = 1;
        dp[1] = 1;

        gap[0] = 0;
        gap[1] = 0;

        int i = 2;

        while (i <= n) {

            dp[i] = (
                dp[i - 1] +
                dp[i - 2] +
                2 * gap[i - 1]
            ) % MOD;

            gap[i] = (
                gap[i - 1] +
                dp[i - 2]
            ) % MOD;

            i++;
        }

        return (int) dp[n];
    }
}
