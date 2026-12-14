class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        // code here
        int n = adj.size();
        boolean visited[] = new boolean[n];
        Queue<Integer> q =new LinkedList<>();
           q.add(0);
           visited[0] = true;
           int count = 0;
           while(!q.isEmpty()){
               int size = q.size();
               for(int y = 0; y < size; y++){
                   int curr = q.remove();
                   if(curr == x){
                       return count;
                   }
                   for(int e : adj.get(curr)){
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