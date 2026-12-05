
import java.util.Arrays;

class Solution {

    int[][] memo;

    public boolean canPartition(int[] nums) {

        int total = 0;

        int i = 0;

        while (i < nums.length) {
            total = total + nums[i];
            i++;
        }

        // Odd sum cannot be divided equally
        if (total % 2 != 0) {
            return false;
        }

        int target = total / 2;

        memo = new int[nums.length][target + 1];

        for (i = 0; i < nums.length; i++) {
            Arrays.fill(memo[i], -1);
        }

        return solve(0, target, nums);
    }

    public boolean solve(int index, int target, int[] nums) {

        // Target achieved
        if (target == 0) {
            return true;
        }

        // No elements left or target exceeded
        if (index == nums.length || target < 0) {
            return false;
        }

        // Already calculated
        if (memo[index][target] != -1) {
            return memo[index][target] == 1;
        }

        // Pick current element
        boolean pick = solve(
            index + 1,
            target - nums[index],
            nums
        );

        // Skip current element
        boolean notPick = solve(
            index + 1,
            target,
            nums
        );

        boolean ans = pick || notPick;

        memo[index][target] = ans ? 1 : 0;

        return ans;
    }
}
