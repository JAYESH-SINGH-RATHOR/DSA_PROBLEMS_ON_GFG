class Solution {
    public int shortestPath(ArrayList<ArrayList<Integer>> adj, 
    int src, int dest) {
        // code here
    int n = adj.size();
    boolean visited[] = new boolean[n];
    Queue<Integer> q = new LinkedList<>();
    q.add(src);
    visited[src] = true;
    int count = 0;
    while(!q.isEmpty()){
       int size = q.size();
       for(int i = 0; i < size; i++){
            int curr = q.remove();
        if(curr == dest){
            return count;
        }
        for(int e :adj.get(curr)){
            if(!visited[e]){
                visited[e] = true;
                q.add(e);
            }
        }
       }
       count++;
    }
    return -1;
    }
}