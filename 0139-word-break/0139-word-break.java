
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

class Solution {

    int[] memo;
    HashSet<String> set;

    public boolean wordBreak(String s, List<String> wordDict) {

        memo = new int[s.length()];
        Arrays.fill(memo, -1);

        // Store dictionary words in HashSet
        set = new HashSet<>(wordDict);

        return solve(0, s);
    }

    public boolean solve(int index, String s) {

        // Entire string successfully divided
        if (index == s.length()) {
            return true;
        }

        // Already calculated
        if (memo[index] != -1) {
            return memo[index] == 1;
        }

        int end = index + 1;

        while (end <= s.length()) {

            // Extract current word
            String word = s.substring(index, end);

            // Check whether word exists
            if (set.contains(word)) {

                // Check remaining string
                if (solve(end, s)) {

                    memo[index] = 1;
                    return true;
                }
            }

            end++;
        }

        // No valid segmentation found
        memo[index] = 0;

        return false;
    }
}
