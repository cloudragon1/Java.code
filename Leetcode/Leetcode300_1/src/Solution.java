/* 递归 */
class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] memo = new int[n];
        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, dfs(nums, memo, i));
        }
        return ans;
    }
    private int dfs(int[] nums, int[] memo, int i) {
        if (memo[i] != 0) {
            return memo[i];
        }
        int res = 0;
        for (int j = 0; j < i; j++) {
            if(nums[j] < nums[i]) {
                res = Math.max(res, dfs(nums, memo, j));
            }
        }
        res++;
        return memo[i] = res;
    }
}