class Solution {
    public int countEdges(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n = adj.size();
        if(n == 0){
            return 0;
        }
        int count = 0;
        boolean visited[] = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < n; i++){
            if(!visited[i]){
                q.add(i);
                visited[i] = true;
                while(!q.isEmpty()){
                    int curr = q.remove();
                    for(int e : adj.get(curr)){
                        count++;
                        if(!visited[e]){
                            visited[e] = true;
                            q.add(e);
                        }
                    }
                }
            }
        }
        return count / 2;
    }
}