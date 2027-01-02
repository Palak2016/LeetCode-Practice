class Solution {
    public int solve(int[][] grid, int row, int col, int[][] dp){
        int m=grid.length;
        int n=grid[0].length;
        if(row<0 || row>=m || col<0 || col>=n) return Integer.MAX_VALUE;
        if(row==m-1 && col==n-1) return grid[row][col];
        if(dp[row][col]!=-1) return dp[row][col];
        int right= solve(grid, row, col+1, dp);
        int down= solve(grid, row+1, col, dp);
        return dp[row][col]=grid[row][col]+ Math.min(right,down);
    }
    public int minPathSum(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int[][] dp=new int[m][n];
        for(int[] rows:dp){
            Arrays.fill(rows,-1);
        }
        return solve(grid, 0,0,dp);
    }
}