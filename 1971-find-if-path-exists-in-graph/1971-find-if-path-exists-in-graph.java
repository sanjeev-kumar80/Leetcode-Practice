class Solution {
    public boolean validPath(int n, int[][] edges, int start, int end) {
        // int n=edges.lenght;
        List<List<Integer>> adj= new ArrayList<>();

        for(int i=0;i<n;i++) adj.add(new ArrayList<>());

        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean [] vis=new boolean[n];
        vis[start]=true;
        bfs(start,adj,vis);
        return vis[end];
    }

    private void bfs(int start,List<List<Integer>> adj,boolean [] vis){
        Queue<Integer> q=new LinkedList<>();
        q.add(start);
        vis[start]=true;

        while(q.size()>0){
            int front =q.remove();

            for(int ele:adj.get(front)){
                if(!vis[ele]){
                    vis[ele]=true;
                    q.add(ele);
                }
            }
        }
    }
}