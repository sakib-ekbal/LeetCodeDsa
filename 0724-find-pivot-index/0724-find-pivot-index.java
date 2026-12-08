class Solution {
    public int pivotIndex(int[] nums) {
        long totalSum = 0;
        long leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            totalSum += nums[i];
        }
        for (int i = 0; i < nums.length; i++) {
            long rightSum = totalSum - leftSum - nums[i];
            if (rightSum == leftSum)
                return i;
            leftSum += nums[i];
        }
        return -1;
    }
}