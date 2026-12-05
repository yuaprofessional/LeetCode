
import java.util.Arrays;

class Solution {

    int[] memo;

    public int coinChange(int[] coins, int amount) {

        memo = new int[amount + 1];

        // -1 means not calculated
        Arrays.fill(memo, -1);

        int ans = solve(coins, amount);

        if (ans >= 1000000000) {
            return -1;
        }

        return ans;
    }

    public int solve(int[] coins, int amount) {

        // Amount successfully formed
        if (amount == 0) {
            return 0;
        }

        // Invalid amount
        if (amount < 0) {
            return 1000000000;
        }

        // Already calculated
        if (memo[amount] != -1) {
            return memo[amount];
        }

        int minCoins = 1000000000;

        int i = 0;

        while (i < coins.length) {

            int result = 1 + solve(
                coins,
                amount - coins[i]
            );

            if (result < minCoins) {
                minCoins = result;
            }

            i++;
        }

        // Store the answer
        memo[amount] = minCoins;

        return memo[amount];
    }
}
