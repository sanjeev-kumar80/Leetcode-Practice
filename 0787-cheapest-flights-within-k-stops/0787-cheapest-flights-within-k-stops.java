class Solution {
    class Pair{
        int node;
        int cost;

        Pair(int node,int cost){
            this.node=node;
            this.cost=cost;
        }
    }

    class Triplet{
        int node;
        int cost;
        int step;
        Triplet(int node,int cost,int step){
            this.node=node;
            this.cost=cost;
            this.step=step;

        }
    }
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<Pair>> adj=new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<flights.length;i++){
            int u=flights[i][0];
            int v=flights[i][1];
            int wt=flights[i][2];

            adj.get(u).add(new Pair(v,wt));
        }

        PriorityQueue<Triplet> q=new PriorityQueue<>((a,b)->a.step-b.step);
        q.add(new Triplet(src,0,0));
        int[] dis=new int[n];
        Arrays.fill(dis,Integer.MAX_VALUE);
        dis[src]=0;

        while(q.size()>0){
            Triplet curr=q.poll();
            int node=curr.node;
            int step=curr.step;
            int cost=curr.cost;

            if(step==k+1) continue;

            for(Pair ele:adj.get(node)){
                int newcost=cost+ele.cost;

                if(newcost<dis[ele.node]){
                    dis[ele.node]=newcost;

                    q.add(new Triplet(ele.node,newcost,step+1));
                }
            }
        }

        if(dis[dst]==Integer.MAX_VALUE) return -1;
        return dis[dst];

    }
}