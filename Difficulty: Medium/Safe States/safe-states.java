class Solution {
    public ArrayList<Integer> safeNodes(ArrayList<ArrayList<Integer>> adj) {
        // Code here
       int n = adj.size();
       ArrayList<ArrayList<Integer>> rev = new ArrayList<>();
       for(int i = 0 ; i < n; i++){
           rev.add(new ArrayList<>());
       }
       Queue<Integer> q = new LinkedList<>();
       ArrayList<Integer> res = new ArrayList<>();
       int outdegree[] = new int[n];
       for(int i = 0; i < n; i++){
           outdegree[i] = adj.get(i).size();
           for(int e : adj.get(i)){
               rev.get(e).add(i);
           }
       }
       for(int i = 0; i < n; i++){
           if(outdegree[i] == 0){
               q.add(i);
           }
       }
       while(!q.isEmpty()){
           int curr = q.remove();
           res.add(curr);
           for(int prev : rev.get(curr)){
               outdegree[prev]--;
               if(outdegree[prev] == 0){
                   q.add(prev);
               }
           }
       }
       Collections.sort(res);
       return res;
    }
}