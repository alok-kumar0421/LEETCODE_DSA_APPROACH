class Solution {
    int M;
    int N;
    int K;
    int MOD = 1000000007;
    int [][][]dp;
    public int solve(int idx, int searchCost, int maxSoFar){
        if(searchCost > K) return 0;
        if(idx==N){
            if(searchCost==K){
                return 1;
            }else{
                return 0;
            }
        }

        if(dp[idx][searchCost][maxSoFar]!=-1){
            return dp[idx][searchCost][maxSoFar];
        }
        int result=0;

        for(int i=1;i<=M;i++){
            if(i>maxSoFar){
                result=(result+solve(idx+1, searchCost+1, i))%MOD;
            }
            else{
                result=(result+solve(idx+1, searchCost, maxSoFar))%MOD;
            }
        }
        return dp[idx][searchCost][maxSoFar]= result%MOD;
    }
    public int numOfArrays(int n, int m, int k) {
        dp = new int[n+1][k+1][m+1];

        for(int[][] x: dp){
            for(int []y:x){
                    Arrays.fill(y,-1);
            }
        }
        M=m;
        N=n;
        K=k;
        return solve(0,0,0);
    }
}