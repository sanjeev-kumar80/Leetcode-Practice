class Solution {

    class Pair{
        int row;
        int col;
        Pair(int row,int col){
            this.row=row;
            this.col=col;
        }
    }
    public int orangesRotting(int[][] grid) {
        int count=0;
        Queue<Pair> q = new ArrayDeque<>();

        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==2){
                    q.add(new Pair(i,j));
                }
                if(grid[i][j]==1) count++;
            }
        }
int ans=0;
        // bfs start hwre 
        while(q.size()>0  && count>0){
            int size=q.size();

            for(int idx=0;idx<size;idx++){
                Pair curr=q.remove();
                int row=curr.row;
                int col=curr.col;

                int [] dr={-1,1,0,0};
                int [] dc={0,0,-1,1};

                for(int i=0;i<4;i++){
                    int nr=row+dr[i];
                    int nc=col+dc[i];
                    if(nr>=0 && nr<grid.length && nc >=0 && nc<grid[0].length && grid[nr][nc]==1){
                        q.add(new Pair(nr,nc));
                        grid[nr][nc]=2;
                        count--;
                    }
                }
                
            }
            ans++;
        }

        if(count==0) return ans;
        return -1;
    }
}