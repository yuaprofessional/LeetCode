
import java.util.Arrays;

class Solution {
    public int eliminateMaximum(int[] dist, int[] speed) {

        int n = dist.length;

        int[] arrivalTime = new int[n];

        // Step 1: Calculate arrival time of every monster

        int i = 0;

        while (i < n) {

            arrivalTime[i] = (dist[i] - 1) / speed[i] + 1;

            i++;
        }

        // Step 2: Sort arrival times

        Arrays.sort(arrivalTime);

        // Step 3: Eliminate monsters in arrival order

        int eliminated = 0;

        i = 0;

        while (i < n) {

            if (arrivalTime[i] <= i) {

                return eliminated;
            }

            eliminated++;

            i++;
        }

        return eliminated;
    }
}
