/*
 * @lc app=leetcode id=448 lang=java
 *
 * [448] Find All Numbers Disappeared in an Array
 */

// @lc code=start

class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> missIntegers = new ArrayList<>();

        int i = 0;
        while (i < nums.length) {
            int trueIdx = nums[i] - 1;

            if(nums[i] != nums[trueIdx]){
                swap(i, trueIdx, nums);
            }
            else{
                i++;
            }
        }
        for(int j = 0; j < nums.length; j++){
            if(nums[j] != j + 1){
                missIntegers.add(j + 1);
            }
        }
        return missIntegers;
    }

    public void swap(int a, int b, int[] nums){
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }
}
// @lc code=end

