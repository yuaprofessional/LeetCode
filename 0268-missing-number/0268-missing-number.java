class Solution {
    public int missingNumber(int[] nums) {

        boolean freq[] = new boolean[nums.length + 1];

        int i = 0;

        while(i < nums.length) {
            freq[nums[i]] = true;
            i++;
        }

        i = 0;

        while(i <= nums.length) {

            if(!freq[i]) {
                return i;
            }

            i++;
        }

        return -1;
    }
}