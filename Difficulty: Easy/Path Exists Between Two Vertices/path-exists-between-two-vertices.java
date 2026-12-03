class Solution {
    public boolean checkPath(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        // code here
     int n = adj.size();
     boolean visited[] = new boolean[n];
     Queue<Integer> q = new LinkedList<>();
     visited[u] = true;
     q.add(u);
        while(!q.isEmpty()){
            int curr = q.remove();
            for(int e : adj.get(curr)){
                if(e == v){
                    return true;
                }
                if(!visited[e]){
                    visited[e] = true;
                    q.add(e);
                }
            }
        }
        return false;
    }
}