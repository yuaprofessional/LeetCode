class Solution {
    public int subarraysDivByK(int[] nums, int k) {

        int freq[] = new int[k];

        freq[0] = 1;

        int prefix = 0;
        int count = 0;

        for(int i = 0; i < nums.length; i++) {

            prefix = (prefix + nums[i]) % k;

            if(prefix < 0) {
                prefix += k;
            }

            count += freq[prefix];

            freq[prefix]++;
        }

        return count;
    }
}