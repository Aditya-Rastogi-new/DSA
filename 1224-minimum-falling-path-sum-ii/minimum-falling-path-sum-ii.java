
class Solution {
    public int minFallingPathSum(int[][] arr) {
        int n = arr.length, m = arr[0].length;

        int[][] dp = new int[n][m];

        for(int i = 0; i < n; i++) {
            Arrays.fill(dp[i], Integer.MAX_VALUE);
        }

        int ans = Integer.MAX_VALUE;

        for(int j = 0; j < m; j++) {
            ans = Math.min(ans, path(arr, 0, j, dp));
        }

        return ans;
    }

    public int[] min(int[][] arr, int r, int c, int[][] dp) {

        int[] min = new int[3];
        min[2] = Integer.MAX_VALUE;

        for(int j = 0; j < arr[0].length; j++) {

            if(j == c) continue;

            int val = path(arr, r, j, dp);

            if(val < min[2]) {
                min[0] = r;
                min[1] = j;
                min[2] = val;
            }
        }

        return min;
    }

    public int path(int[][] arr, int r, int c, int[][] dp) {

        int n = arr.length;

        if(r == n - 1) {
            return arr[r][c];
        }

        if(dp[r][c] != Integer.MAX_VALUE) {
            return dp[r][c];
        }

        int[] next = min(arr, r + 1, c, dp);

        dp[r][c] = arr[r][c] + next[2];

        return dp[r][c];
    }
}
