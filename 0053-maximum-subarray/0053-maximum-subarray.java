class Solution {
    public int maxSubArray(int[] nums) {
        int sum = nums[0];
        int max_sum = nums[0];
        for(int i=1;i<nums.length;i++){
            sum = Math.max(nums[i],nums[i]+sum);
            max_sum = Math.max(sum,max_sum);
        }
        return max_sum;
    }
}