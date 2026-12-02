import java.util.HashMap;

class Solution {
    public int numberOfSubarrays(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int prefix = 0;
        int count = 0;

        for(int i = 0; i < nums.length; i++) {

            if(nums[i] % 2 != 0) {
                prefix++;
            }

            int required = prefix - k;

            if(map.containsKey(required)) {
                count += map.get(required);
            }

            map.put(prefix, map.getOrDefault(prefix, 0) + 1);
        }

        return count;
    }
}