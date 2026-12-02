class Solution {
    class Pair{
        int row;
        int col;

        public Pair(int row,int col){
            this.row=row;
            this.col=col;
        }
    }
    public int numIslands(char[][] grid) {
        int m=grid.length;
        int n=grid[0].length;

        boolean[][] vis=new boolean[m][n];
        int count=0;

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(vis[i][j]==false && grid[i][j]=='1'){
                    bfs(i,j,vis,grid);
                    count++;
                }
            }
        }
        return count;
    }

    private void bfs(int i,int j,boolean[][] vis,char[][] grid){

        int m=grid.length;
        int n=grid[0].length;
        Queue<Pair> q=new LinkedList<>();
        q.add(new Pair(i,j));
        vis[i][j]=true;

        while(q.size()>0){
            Pair curr=q.poll();
            int row=curr.row;
            int col=curr.col;

            int[] dr={-1,0,1,0};
            int[] dc={0,1,0,-1};

            for(int k=0;k<4;k++){
                int newrow=row+dr[k];
                int newcol=col+dc[k];

                if(newrow >-1 && newrow <m && newcol>-1 && newcol<n && vis[newrow][newcol]==false && grid[newrow][newcol]=='1'){
                    q.add(new Pair(newrow,newcol));
                    vis[newrow][newcol]=true;
                }
            }
        }
    }
}