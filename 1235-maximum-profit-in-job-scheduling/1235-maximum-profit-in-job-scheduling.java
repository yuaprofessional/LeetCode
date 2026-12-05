
import java.util.Arrays;

class Solution {

    int[] memo;
    int[][] jobs;
    int n;

    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {

        n = startTime.length;

        jobs = new int[n][3];

        // Store all jobs together
        int i = 0;

        while (i < n) {

            jobs[i][0] = startTime[i];
            jobs[i][1] = endTime[i];
            jobs[i][2] = profit[i];

            i++;
        }

        // Sort jobs by starting time
        Arrays.sort(jobs, (a, b) -> a[0] - b[0]);

        memo = new int[n];

        Arrays.fill(memo, -1);

        return solve(0);
    }

    public int solve(int index) {

        // No jobs remaining
        if (index == n) {
            return 0;
        }

        // Already calculated
        if (memo[index] != -1) {
            return memo[index];
        }

        // Choice 1: Skip current job
        int skip = solve(index + 1);

        // Choice 2: Pick current job
        int next = findNext(index);

        int pick = jobs[index][2] + solve(next);

        // Take maximum profit
        memo[index] = Math.max(pick, skip);

        return memo[index];
    }

    public int findNext(int index) {

        int low = index + 1;
        int high = n - 1;

        int target = jobs[index][1];

        int ans = n;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (jobs[mid][0] >= target) {

                ans = mid;
                high = mid - 1;

            } else {

                low = mid + 1;
            }
        }

        return ans;
    }
}
