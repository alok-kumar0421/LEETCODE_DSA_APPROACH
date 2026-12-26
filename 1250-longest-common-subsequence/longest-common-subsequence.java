class Solution {
    int[][] dp;
    public int solve(String s1, String s2, int i, int j){
        if(i>=s1.length() || j>=s2.length()){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(s1.charAt(i)==s2.charAt(j)){
            return dp[i][j]= 1+solve(s1,s2,i+1,j+1);
        }
        return dp[i][j]= Math.max(solve(s1,s2,i+1,j),solve(s1,s2,i,j+1));
    }
    public int longestCommonSubsequence(String t1, String t2) {
        dp = new int[1001][1001];
        for(int [] x: dp){
            Arrays.fill(x,-1);
        }
        return solve(t1, t2, 0, 0);
    }
}