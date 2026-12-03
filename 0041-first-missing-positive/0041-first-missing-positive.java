class Solution {
    public int firstMissingPositive(int[] nums) {

        int i = 0;

        // Step 1: Place numbers in their correct positions
        while (i < nums.length) {

            int correctIndex = nums[i] - 1;

            if (nums[i] >= 1 &&
                nums[i] <= nums.length &&
                nums[i] != nums[correctIndex]) {

                int temp = nums[i];
                nums[i] = nums[correctIndex];
                nums[correctIndex] = temp;

            } else {
                i++;
            }
        }

        // Step 2: Find the first incorrect position
        i = 0;

        while (i < nums.length) {

            if (nums[i] != i + 1) {
                return i + 1;
            }

            i++;
        }

        return nums.length + 1;
    }
}