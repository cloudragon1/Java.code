class Solution {
    public int maxSubArray(int[] nums) {
        int ans = Integer.MIN_VALUE;
        int f = 0;
        for (int n : nums) {
            f = Math.max(f, 0) + n;
            ans = Math.max(ans, f);
        }
        return ans;
    }
}