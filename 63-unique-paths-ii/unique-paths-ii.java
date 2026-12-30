class Solution {
    int[][]dp;
    int m;
    int n;
    public int solve(int[][] grid, int i, int j){
        if(i>=m || j>=n || grid[i][j]==1)return 0;

        if(i==m-1 && j==n-1)return 1;
        if(dp[i][j]!=-1){
            return dp[i][j];
        }

        return dp[i][j]= solve(grid,i+1,j)+solve(grid,i,j+1);
    }
    public int uniquePathsWithObstacles(int[][] grid) {
        m=grid.length;
        n=grid[0].length;
        dp = new int[m][n];
        for(int[]x:dp){
            Arrays.fill(x,-1);
        }
        return solve(grid,0,0);
    }
}