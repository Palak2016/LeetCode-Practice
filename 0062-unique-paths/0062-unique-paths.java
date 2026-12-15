class Solution {
    public int solve(int m,int n, int row,int col, int[][] dp){
        if(row<0 || row>=m || col<0 || col>=n ) return 0;
        if(row==m-1 && col==n-1) return 1;
        if(dp[row][col]!=-1) return dp[row][col];
        int down=solve(m,n,row+1,col,dp);
        int right=solve(m,n,row,col+1,dp);
        return dp[row][col]=right+down;
    }
    public int uniquePaths(int m, int n) {
        int[][] dp=new int[m][n];
        for(int[] rows:dp){
            Arrays.fill(rows,-1);
        }
        return solve(m,n,0,0,dp);
    }
}