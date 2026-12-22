class Solution {

    public int solve(int[][] nums, int idx, int prev,int[][] dp){
        if(idx>=nums.length)return 0;
        if(dp[idx][prev+1]!=-1){
            return dp[idx][prev+1];
        }
        int take = 0;
        if(prev==-1 || nums[idx][0]>nums[prev][1]){
            take = 1+solve(nums,idx+1,idx,dp);
        }
        int skip = solve(nums,idx+1,prev,dp);

        return dp[idx][prev+1]= Math.max(take,skip);
    }
    public int findLongestChain(int[][] nums) {
        int[][] dp = new int[nums.length+1][nums.length+1];
        for(int [] arr : dp){
            Arrays.fill(arr,-1);
        }
        Arrays.sort(nums,(a,b)->a[0]-b[0]);
        return solve(nums,0,-1,dp);
    }
}