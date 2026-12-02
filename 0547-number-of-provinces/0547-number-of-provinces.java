class Solution {
    public int findCircleNum(int[][] board) {
        int n=board.length;
        boolean [] vis=new boolean [n];
        int count=0;

        for(int i=0;i<board.length;i++){
            if(!vis[i]){
                bfs(i,vis,board);
                count++;
            }
        }
        return count;

    }

    private static void bfs(int idx,boolean[] vis,int [][ ] board){
        Queue<Integer> q=new LinkedList<>();

        q.add(idx);
        vis[idx]=true;

        while(q.size()>0){
            int curr=q.poll();
            for(int j=0;j<board.length;j++){
                if(board[curr][j]==1 && vis[j]==false){
                    q.add(j);
                    vis[j]=true;
                }
            }

        }
    }
}