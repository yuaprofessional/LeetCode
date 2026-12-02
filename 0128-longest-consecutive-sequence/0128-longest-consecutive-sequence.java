import java.util.HashSet;

class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        // Step 1: Store all numbers
        for(int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        int maxLength = 0;

        // Step 2: Check each number
        for(int num : set) {

            // Step 3: Find the beginning of a sequence
            if(!set.contains(num - 1)) {

                int curr = num;
                int count = 1;

                // Step 4: Count consecutive numbers
                while(set.contains(curr + 1)) {
                    curr++;
                    count++;
                }

                // Step 5: Update maximum
                maxLength = Math.max(maxLength, count);
            }
        }

        return maxLength;
    }
}