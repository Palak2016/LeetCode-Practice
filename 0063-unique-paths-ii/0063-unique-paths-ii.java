class Solution {
    public int solve(int[][] obstacleGrid,int row,int col, int[][] dp){
        int m=obstacleGrid.length;
        int n=obstacleGrid[0].length;
        if(row<0 || row>=m || col<0 || col>=n || obstacleGrid[row][col]==1) return 0;
        if(row==m-1 && col==n-1) return 1;
        if(dp[row][col]!=-1) return dp[row][col];
        int down= solve(obstacleGrid, row+1, col, dp);
        int right=solve(obstacleGrid, row, col+1,dp);
        return dp[row][col]=right+down;
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m=obstacleGrid.length;
        int n=obstacleGrid[0].length;
        int[][] dp=new int[m][n];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return solve(obstacleGrid, 0,0,dp);
    }
}