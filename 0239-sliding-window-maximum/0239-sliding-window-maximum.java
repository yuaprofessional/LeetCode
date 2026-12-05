
import java.util.*;

class Solution {

    public int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;

        int[] result = new int[n - k + 1];

        // Max Heap: stores {value, index}
        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> b[0] - a[0]);

        int i = 0;

        while (i < n) {

            // Add current element and its index
            int[] current = new int[2];

            current[0] = nums[i];
            current[1] = i;

            pq.add(current);

            // Remove elements outside the window
            while (!pq.isEmpty() && pq.peek()[1] <= i - k) {

                pq.poll();
            }

            // Window is ready
            if (i >= k - 1) {

                result[i - k + 1] = pq.peek()[0];
            }

            i++;
        }

        return result;
    }
}
