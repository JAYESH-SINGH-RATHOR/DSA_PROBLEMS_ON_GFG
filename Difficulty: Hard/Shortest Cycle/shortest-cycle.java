class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int n = adj.size();
        int count =  Integer.MAX_VALUE;
        Queue<Integer> q = new LinkedList<>();
        int parent[] = new int[n];
        int dist[] = new int[n];
        Arrays.fill(dist , Integer.MAX_VALUE);
        Arrays.fill(parent , Integer.MAX_VALUE);
        for(int i = 0; i < n; i++){
        boolean visited[] = new boolean[n];
            if(!visited[i]){
                visited[i] = true;
                dist[i] = 0;
                q.add(i);
                while(!q.isEmpty()){
                    int curr = q.remove();
                    for(int e : adj.get(curr)){
                        if(!visited[e]){
                            visited[e] = true;
                            dist[e] = dist[curr] + 1;
                            parent[e] = curr;
                            q.add(e);
                        }
                        else if(e != parent[curr]){
                         int cycleLength = dist[curr] + dist[e] + 1;
                         count = Math.min(count , cycleLength);
                        }
                    }
                }
            }
        }
        return count == Integer.MAX_VALUE ? -1 : count;
    }
}