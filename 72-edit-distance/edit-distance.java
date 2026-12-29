class Solution {
    int m;
    int n;
    int [][]dp;
    public int solve(String w1, String w2, int i, int j){
        if(i==m){
            return n-j;
        }
        if(j==n){
            return m-i;
        }

        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(w1.charAt(i)==w2.charAt(j)){
            return dp[i][j] = solve(w1,w2,i+1,j+1);
        }

        int insert = 1+solve(w1,w2,i,j+1);
        int delete = 1+solve(w1,w2,i+1,j);
        int replace = 1+solve(w1,w2,i+1,j+1);

        return dp[i][j] = Math.min(Math.min(insert,delete),replace);
    }
    public int minDistance(String w1, String w2) {

        m = w1.length();
        n = w2.length();

        dp = new int[m][n];
        for(int[] x : dp){
            Arrays.fill(x,-1);
        }

        return solve(w1,w2,0,0);
    }
}