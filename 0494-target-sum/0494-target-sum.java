class Solution {
    public int findTargetSumWays(int[] nums, int target) {

        int n = nums.length;

        int totalSum = 0;

        int i = 0;

        while(i < n) {
            totalSum += nums[i];
            i++;
        }

        if(Math.abs(target) > totalSum) {
            return 0;
        }

        if((totalSum + target) % 2 != 0) {
            return 0;
        }

        int requiredSum = (totalSum + target) / 2;

        int dp[][] = new int[n + 1][requiredSum + 1];

        dp[0][0] = 1;

        i = 1;

        while(i <= n) {

            int num = nums[i - 1];

            int j = 0;

            while(j <= requiredSum) {

                dp[i][j] = dp[i - 1][j];

                if(num <= j) {

                    dp[i][j] += dp[i - 1][j - num];
                }

                j++;
            }

            i++;
        }

        return dp[n][requiredSum];
    }
}