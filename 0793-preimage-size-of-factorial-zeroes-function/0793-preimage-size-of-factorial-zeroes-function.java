class Solution {
    public int preimageSizeFZF(int k) {
        return (int) (fact(k + 1) - fact(k));
    }

    public long fact(long k) {
        long low = 0;
        long high = 5 * k;
        while (low < high) {
            long mid = low + (high - low) / 2;
            long count = 0;
            long temp = mid;
            while (temp >= 5) {
                temp /= 5;
                count += temp;
            }
            if (count >= k) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}