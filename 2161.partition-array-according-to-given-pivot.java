/*
 * @lc app=leetcode id=2161 lang=java
 *
 * [2161] Partition Array According to Given Pivot
 */

// @lc code=start
class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int[] ans = new int[nums.length];
        int idx = 0;
        for(int num : nums){
            if(num < pivot){
                ans[idx++] = num;
            }
        }
        for(int num : nums){
            if(num == pivot){
                ans[idx++] = num;
            }
        }
        for(int num : nums){
            if(num > pivot){
                ans[idx++] = num;
            }
        }
        return ans;
    }
}
// @lc code=end

