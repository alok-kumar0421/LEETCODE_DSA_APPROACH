// class Solution {
//     // public int fibo(int n, int[]dp){
//     //     if(n<=1)return n;
//     //     if(dp[n]!=-1)return dp[n];
//     //     return dp[n]=fibo(n-1,dp)+fibo(n-2,dp);
//     // }
//     public int fib(int n) {
//         // int [] dp = new int[n+1];
//         // Arrays.fill(dp,-1);
//         // int x = fibo(n,dp);
//         // return x;

        
//     }
// }




class Solution {
    public int fib(int n) {
        int[] dp = new int [n+2];
        dp[0]=0;
        dp[1]=1;
        for(int i=2;i<dp.length;i++){
            dp[i] = dp[i-1]+dp[i-2];
        }

        return dp[n];
    }
}