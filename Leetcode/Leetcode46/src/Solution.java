import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> permute(int[] nums) {
        int n = nums.length;
        List<Integer> path = Arrays.asList(new Integer[n]);
        boolean[] used = new boolean[n];
        List<List<Integer>> ans = new ArrayList<>();
        dfs(0, nums, ans, path, used);
        return ans;
    }

    private void dfs(int i, int[] nums, List<List<Integer>> ans, List<Integer> path, boolean[] used) {
        if (i == nums.length) {
            ans.add(new ArrayList<>(path));
            return;
        }
        for (int j = 0; j < nums.length; j++) {
            if (!used[j]) {
                path.set(i, nums[j]);
                used[j] = true;
                dfs(i + 1, nums, ans, path, used);
                used[j] = false;
            }
        }
    }
}