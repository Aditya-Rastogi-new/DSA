class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m + 1][n + 1];
        for(int i = 0; i<=m; i++){
            for(int j = 0; j<= n; j++){
                dp[i][j] = -1;
            }
        }
        return paths(m, n, dp);
    }

    public int paths(int r, int c, int[][] dp) {
        if (r == 1 && c == 1) return 1;
        if(r == 0 || c == 0) return 0;
        if (dp[r][c] != -1) return dp[r][c];
        return dp[r][c] = paths(r - 1, c, dp) + paths(r, c - 1, dp);
    }
}