class Solution {
    public int solve(int [] nums, int idx, int prev,int [][] dp){
        if(idx>=nums.length){
            return 0;
        }
        if(dp[idx][prev+1]!=-1){
            return dp[idx][prev+1];
        }
        int take=-1;
        if(prev==-1 || nums[prev]<nums[idx]){
            take = 1+solve(nums,idx+1,idx,dp);
        }
        int skip = solve(nums,idx+1,prev,dp);

        return dp[idx][prev+1]= Math.max(take,skip);
    }
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int [][] dp = new int[n+1][n+1];
        for(int [] arr : dp){
            Arrays.fill(arr,-1);
        }
        return solve(nums,0,-1,dp);
    }
}