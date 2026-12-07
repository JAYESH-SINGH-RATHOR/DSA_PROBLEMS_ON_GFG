class Solution {
    public int findCheapestCost(int V, int[][] edges, int src, 
    int dst, int k) {
        Queue<int[]> q = new LinkedList<>();
        int dist[] = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        for (int e[] : edges) {
            int u = e[0];
            int v = e[1];
            int wt = e[2];
            adj.get(u).add(new int[] {v, wt});
        }
        q.add(new int[] {src, 0});
        int count = 0;
        while (!q.isEmpty() && count <= k) {
            int size = q.size();
            for (int x = 0; x < size; x++) {
                int curr[] = q.remove();
                int c = curr[0];
                int wt = curr[1];
                for (int e[] : adj.get(c)) {
                    int next = e[0];
                    int nextWt = e[1];
                    if (wt + nextWt < dist[next]) {
                        dist[next] = wt + nextWt;
                        q.add(new int[] {next, dist[next]}); 
                    }
                }
            }
            count++;
        }

        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }
}
