class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int[][] dp=new int[n][n+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);

        }
        return solve(nums,0,-1,dp);
    }
    public int solve(int[] nums,int idx,int prev,int[][] dp){
        if(idx==nums.length){
            return 0;
        }
        if(dp[idx][prev+1]!=-1){
            return dp[idx][prev+1];
        }
        int notake=solve(nums,idx+1,prev,dp);
        int take=0;
        if(prev==-1 || nums[idx]>nums[prev]){
            take=1+solve(nums,idx+1,idx,dp);
        }
        dp[idx][prev+1]=Math.max(notake,take);
        return dp[idx][prev+1];
    }
}