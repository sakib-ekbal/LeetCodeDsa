class Solution {
    public int valueAfterKSeconds(int n, int k) {
        int[] arr = new int[n];
        int[] sum = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = 1;
        }
        int mod = (int) (Math.pow(10, 9) + 7);
        for (int i = 0; i < k; i++) {
            sum[0] = arr[0];
            for (int j = 1; j < n; j++) {
                sum[j] = (sum[j - 1] + arr[j]) % mod;
            }
            for (int j = 0; j < n; j++) {
                arr[j] = sum[j];
            }
        }
        return arr[n - 1];
    }
}