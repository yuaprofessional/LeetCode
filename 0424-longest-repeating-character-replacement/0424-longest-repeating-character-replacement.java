
class Solution {

    public int characterReplacement(String s, int k) {

        int[] freq = new int[26];

        int left = 0;
        int right = 0;

        int maxFreq = 0;
        int maxLength = 0;

        while (right < s.length()) {

            // Add current character
            int index = s.charAt(right) - 'A';

            freq[index]++;

            // Update maximum frequency
            if (freq[index] > maxFreq) {
                maxFreq = freq[index];
            }

            // Check if window is invalid
            while ((right - left + 1) - maxFreq > k) {

                int leftIndex = s.charAt(left) - 'A';

                freq[leftIndex]--;

                left++;
            }

            // Update maximum window length
            int windowLength = right - left + 1;

            if (windowLength > maxLength) {
                maxLength = windowLength;
            }

            right++;
        }

        return maxLength;
    }
}
