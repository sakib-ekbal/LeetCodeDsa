class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int arr[] = new int[n];
        int left = 0;
        int right = n - 1;
        int k = n - 1;
        while (left <= right) {
            if (nums[left] * nums[left] > nums[right] * nums[right]) {
                arr[k--] = nums[left] * nums[left];
                left++;
            } else {
                arr[k--] = nums[right] * nums[right];
                right--;
            }
        }
        return arr;
    }
}