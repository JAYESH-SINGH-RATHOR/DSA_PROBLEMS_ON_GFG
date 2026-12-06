class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int n = adj.size();
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        for(int i = 0; i < n; i++){
            res.add(new ArrayList<>()); // because starting node 
            // ka koi ancestor nhi hota
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < n; i++){
        boolean visited[] = new boolean[n];
            if(!visited[i]){
                visited[i] = true;
                q.add(i);
                while(!q.isEmpty()){
                    int curr = q.remove();
                    for(int e : adj.get(curr)){
                        if(!visited[e]){
                            visited[e] = true;
                            q.add(e);
                            res.get(e).add(i);
                        }
                    }
                }
            }
        }
            return res;
    }
}