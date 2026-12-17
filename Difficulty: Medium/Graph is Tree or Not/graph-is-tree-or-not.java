class Solution {
    public boolean isTree(int V, int[][] edges) {
        // code here
        
        boolean visited[] = new boolean[V];
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < V; i++){
            adj.add(new ArrayList<>());
        }
        for(int e[] : edges){
            int u = e[0];
            int v = e[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
           if(dfs(0, visited, adj, -1)){
               return false;
           }
        for(int i = 0; i < V; i++){
            if(!visited[i]){
                return false;
            }
        }
        return true;
    }
    boolean dfs(int curr , boolean visited[] ,
    ArrayList<ArrayList<Integer>> adj , int parent){
        visited[curr] = true;
        for(int e : adj.get(curr)){
            if(!visited[e]){
                if(dfs(e , visited , adj , curr)){
                    return true;
                }
            }
            else if(e != parent){
                return true;
            }
        }
        return false;
    }
}