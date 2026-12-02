class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj){
        // code here
        int n = adj.size();
        boolean visited[] = new boolean[n];
        boolean pathvisited[] = new boolean[n];
        for(int i = 0; i < n; i++){
            if(!visited[i]){
                if(dfs(i , visited , pathvisited , adj )){
                    return true;
                }
            }
        }
        return false;
    }
    boolean dfs(int curr , boolean visited[] , boolean pathvisited[] , 
    ArrayList<ArrayList<Integer>> adj){
        visited[curr] = true;
        pathvisited[curr] = true;
        for(int e : adj.get(curr)){
            if(pathvisited[e]){
                return true;
            }
            if(!visited[e]){
                if(dfs(e , visited , pathvisited , adj)){
                    return true;
                }
            }
        }
        pathvisited[curr] = false;
        return false;
    }
}