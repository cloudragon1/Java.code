import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (p, q) -> p[0] - q[0]);
        int n = intervals.length;
        List<int[]> ans = new ArrayList<>();
        int left = Integer.MAX_VALUE;
        int right = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            left = Math.min(left, intervals[i][0]);
            right = Math.max(right, intervals[i][1]);
            if (i == n - 1 || intervals[i + 1][0] > right) {
                ans.add(new int[] {left, right});
                left = Integer.MAX_VALUE;
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}