import java.util.HashMap;

class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {

        HashMap<Long, Integer> map = new HashMap<>();

        map.put(0L, -1);

        long prefix = 0;

        int i = 0;

        while(i < nums.length) {

            prefix = prefix + nums[i];

            long rem;

            if(k == 0) {
                rem = prefix;
            }
            else {
                rem = prefix % k;
            }

            if(map.containsKey(rem)) {

                int prevIndex = map.get(rem);

                if(i - prevIndex >= 2) {
                    return true;
                }
            }
            else {
                map.put(rem, i);
            }

            i++;
        }

        return false;
    }
}