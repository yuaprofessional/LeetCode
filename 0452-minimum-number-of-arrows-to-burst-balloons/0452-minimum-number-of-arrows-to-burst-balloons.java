import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int findMinArrowShots(int[][] points) {

        Arrays.sort(points, (a,b) -> Integer.compare(a[1], b[1]));

        int arrows = 1;

        int arrowPosition = points[0][1];

        int i = 1;

        while (i < points.length) {

            if (points[i][0] <= arrowPosition) {

                // Current balloon is already burst.
                // No new arrow is required.

            } else {

                // Current balloon cannot be burst
                // by the previous arrow.

                arrows++;

                arrowPosition = points[i][1];
            }

            i++;
        }

        return arrows;
    }
}