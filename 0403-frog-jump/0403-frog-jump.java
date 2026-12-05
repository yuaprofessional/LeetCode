
import java.util.Arrays;
import java.util.HashMap;

class Solution {

    int[][] memo;
    HashMap<Integer, Integer> map;

    public boolean canCross(int[] stones) {

        int n = stones.length;

        // First jump must be 1
        if (stones[1] != 1) {
            return false;
        }

        memo = new int[n][n + 1];

        for (int i = 0; i < n; i++) {
            Arrays.fill(memo[i], -1);
        }

        // Store stone position and its index
        map = new HashMap<>();

        int i = 0;

        while (i < n) {
            map.put(stones[i], i);
            i++;
        }

        return solve(1, 1, stones);
    }

    public boolean solve(int index, int lastJump, int[] stones) {

        // Reached the last stone
        if (index == stones.length - 1) {
            return true;
        }

        // Already calculated
        if (memo[index][lastJump] != -1) {
            return memo[index][lastJump] == 1;
        }

        int nextJump = lastJump - 1;

        while (nextJump <= lastJump + 1) {

            if (nextJump > 0) {

                int nextPosition = stones[index] + nextJump;

                // Check whether a stone exists
                if (map.containsKey(nextPosition)) {

                    int nextIndex = map.get(nextPosition);

                    if (solve(nextIndex, nextJump, stones)) {

                        memo[index][lastJump] = 1;
                        return true;
                    }
                }
            }

            nextJump++;
        }

        memo[index][lastJump] = 0;

        return false;
    }
}
