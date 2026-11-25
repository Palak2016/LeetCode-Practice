class Pair{
    int row;
    int col;
    int tm;
    public Pair(int row,int col, int tm){
        this.row=row;
        this.col=col;
        this.tm=tm;
    }

}
class Solution {
    public int orangesRotting(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        Queue<Pair> q=new LinkedList<>();
        int fresh=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    q.offer(new Pair(i,j,0));
                }
                else if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        if(fresh==0) return 0;
        int min=0;
        int[][] dirs={{-1,0},{1,0},{0,-1},{0,1}};
        while(!q.isEmpty()){
            Pair curr=q.poll();
            int r=curr.row;
            int c=curr.col;
            int tm=curr.tm;

            min=Math.max(min,tm);
            for(int[] d:dirs){
                int nr=r+d[0];
                int nc=c+d[1];
                if(nr>=0 && nr<m && nc>=0 && nc<n && grid[nr][nc]==1){
                    grid[nr][nc]=2;
                    fresh--;
                    q.offer(new Pair(nr,nc,tm+1));
                }
            }
        }
        return fresh==0 ? min:-1;

        
    }
}