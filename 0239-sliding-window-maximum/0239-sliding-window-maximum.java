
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
            pq.add(new int[]{nums[i], i});

            // Remove elements outside the window
            while (pq.peek()[1] <= i - k) {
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
