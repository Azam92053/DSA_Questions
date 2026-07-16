/*
 * @lc app=leetcode id=3 lang=java
 *
 * [3] Longest Substring Without Repeating Characters
 */

// @lc code=start

import java.util.HashSet;
import java.util.Set;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length() == 0) return 0;
        Set<Character> set = new HashSet<>();

        int maxCount = 0;
        int l = 0; 

        for(int r = 0; r < s.length(); r++){

            while (set.contains(s.charAt(r))) {
                set.remove(s.charAt(l));
                l++;
            }
            set.add(s.charAt(r));

            maxCount = Math.max(maxCount, r - l + 1);
        }

        return maxCount;
    }
}
// @lc code=end

