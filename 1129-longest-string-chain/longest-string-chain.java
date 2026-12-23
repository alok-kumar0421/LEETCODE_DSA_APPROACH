class Solution {
    int [][]dp;
    public boolean check(String str1, String str2){
        int i=0;
        int j=0;
        while(i<str2.length() && j<str1.length()){
            if(str2.charAt(i)==str1.charAt(j)){
                i++;
            }
            j++;
        }
        return i==str2.length();
    }
    public int solve(String[] nums, int idx, int prev){
        if(idx>=nums.length){
            return 0;
        }
        if(dp[idx][prev+1]!=-1){
            return dp[idx][prev+1];
        }
        int take=0;
        if(prev==-1 || ((nums[idx].length()-nums[prev].length()==1)&& check(nums[idx],nums[prev]))){
            take = 1+solve(nums,idx+1,idx);
        }
        int skip = solve(nums,idx+1,prev);

        return dp[idx][prev+1]= Math.max(take,skip);
    }
    public int longestStrChain(String[] nums) {
        dp =new int[nums.length+1][nums.length+1];
        for(int[] str : dp){
            Arrays.fill(str,-1);
        }
        Arrays.sort(nums,(a,b)->a.length()-b.length());
        return solve(nums,0,-1);
    }
}