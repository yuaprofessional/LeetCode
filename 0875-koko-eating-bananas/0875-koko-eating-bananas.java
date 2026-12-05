
class Solution {

    public int minEatingSpeed(int[] piles, int h) {

        int maximum = piles[0];

        int i = 0;

        while (i < piles.length) {

            if (piles[i] > maximum) {
                maximum = piles[i];
            }

            i++;
        }

        int low = 1;
        int high = maximum;

        while (low < high) {

            int mid = low + (high - low) / 2;

            long totalHours = calculateHours(piles, mid);

            if (totalHours <= h) {

                high = mid;

            } else {

                low = mid + 1;
            }
        }

        return low;
    }

    public long calculateHours(int[] piles, int speed) {

        long totalHours = 0;

        int i = 0;

        while (i < piles.length) {

            int hoursNeeded = piles[i] / speed;

            if (piles[i] % speed != 0) {
                hoursNeeded++;
            }

            totalHours = totalHours + hoursNeeded;

            i++;
        }

        return totalHours;
    }
}
