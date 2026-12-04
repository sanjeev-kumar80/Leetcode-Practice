class Solution {

    class Pair {
        int node;
        double prob;

        Pair(int node, double prob) {
            this.node = node;
            this.prob = prob;
        }
    }

    public double maxProbability(int n, int[][] edges,double[] succProb,int start, int end) {

        List<List<Pair>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build undirected graph
        for(int i = 0; i < edges.length; i++) {

            int u = edges[i][0];
            int v = edges[i][1];

            double wt = succProb[i];

            adj.get(u).add(new Pair(v, wt));
            adj.get(v).add(new Pair(u, wt));
        }

        // Maximum probability PriorityQueue
        PriorityQueue<Pair> pq =
            new PriorityQueue<>((a,b) ->
                Double.compare(b.prob, a.prob));

        double[] prob = new double[n];

        prob[start] = 1.0;

        pq.add(new Pair(start, 1.0));

        while(!pq.isEmpty()) {

            Pair curr = pq.poll();

            int node = curr.node;
            double currProb = curr.prob;

            if(currProb < prob[node]) {
                continue;
            }

            if(node == end) {
                return currProb;
            }

            for(Pair nei : adj.get(node)) {

                double newProb = currProb * nei.prob;

                if(newProb > prob[nei.node]) {

                    prob[nei.node] = newProb;

                    pq.add(new Pair(nei.node, newProb));
                }
            }
        }

        return 0.0;
    }
}