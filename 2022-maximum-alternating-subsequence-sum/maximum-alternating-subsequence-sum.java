class Solution {
    int n;
    public long solve(int[]nums, int idx, boolean flag,long[][]dp){
        if(idx>=n)return 0;
        int f = flag?1:0;
        if(dp[idx][f]!=-1){
            return dp[idx][f];
        }
        long skip = solve(nums,idx+1,flag,dp);
        long val = nums[idx];
        if(flag==false){
            val=-1*val;
        }
        long take = solve(nums,idx+1,!flag,dp)+val;

        return dp[idx][f]= Math.max(skip,take);
    }
    public long maxAlternatingSum(int[] nums) {
        n = nums.length;
        long[][] dp = new long[n+1][2];
        int x = dp.length;
        for(long [] y : dp){
            Arrays.fill(y,-1);
        }
       
        return solve(nums,0,true,dp);
    }
}