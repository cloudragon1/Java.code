import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        dfs(0, candidates, target, path, ans);
        return ans;
    }

    private void dfs(int i, int[] candidates, int leave, List<Integer> path, List<List<Integer>> ans) {
        if (leave == 0) {
            ans.add(new ArrayList<>(path));
            return;
        }
        if (i == candidates.length || leave < 0) {
            return;
        }
        dfs(i + 1, candidates, leave, path, ans);
        path.add(candidates[i]);
        dfs(i, candidates, leave - candidates[i], path, ans);
        path.remove(path.size() - 1);
    }
}