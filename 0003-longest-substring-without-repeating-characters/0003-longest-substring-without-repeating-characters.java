
import java.util.HashSet;

class Solution {

    public int lengthOfLongestSubstring(String s) {

        HashSet<Character> set = new HashSet<>();

        int left = 0;
        int right = 0;

        int maxLength = 0;

        while (right < s.length()) {

            char ch = s.charAt(right);

            // Remove duplicates
            while (set.contains(ch)) {

                set.remove(s.charAt(left));

                left++;
            }

            // Add current character
            set.add(ch);

            // Calculate window length
            int length = right - left + 1;

            if (length > maxLength) {
                maxLength = length;
            }

            right++;
        }

        return maxLength;
    }
}
