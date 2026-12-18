import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        int[] queens = new int[n];
        boolean[] col = new boolean[n];
        boolean[] diag1 = new boolean[2 * n - 1];
        boolean[] diag2 = new boolean[2 * n - 1];
        dfs(0, queens, col, diag1, diag2, ans);
        return ans;
    }
    private void dfs(int row, int[] queens, boolean[] col, boolean[] diag1, boolean[] diag2, List<List<String>> ans) {
        int n = col.length;
        if (row == n) {
            List<String> board = new ArrayList<>(n);
            for (int queen : queens) {
                char[] r = new char[n];
                Arrays.fill(r, '.');
                r[queen] = 'Q';
                board.add(new String(r));
            }
            ans.add(board);
            return;
        }
        for (int i = 0; i < n; i++) {
            int rc = row - i + n - 1;
            if (!col[i] && !diag1[row + i] && !diag2[rc]) {
                queens[row] = i;
                col[i] = diag1[row + i] = diag2[rc] = true;
                dfs(row + 1, queens, col, diag1, diag2, ans);
                col[i] = diag1[row + i] = diag2[rc] = false;
            }
        }
    }
}