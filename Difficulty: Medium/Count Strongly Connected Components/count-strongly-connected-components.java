class Solution {
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n = adj.size();
        int count = 0; 
        boolean visited[] = new boolean[n];
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < n; i++){
            if(!visited[i]){
                dfsOne(i , visited , st , adj);
            }
        }
        ArrayList<ArrayList<Integer>> transpose = new ArrayList<>();
        for(int i = 0; i < n; i++){
            transpose.add(new ArrayList<>());
        }
        for(int i = 0; i < n; i++){
           for(int e : adj.get(i)){
               transpose.get(e).add(i);
           }
        }
        
        visited = new boolean[n];
        while(!st.isEmpty()){
            int curr = st.pop();
            if(!visited[curr]){
                dfsTwo(curr , visited , transpose);
                count++;
            }
        }
        return count;
    }
    void dfsOne(int curr , boolean visited[] , Stack<Integer> st ,
    ArrayList<ArrayList<Integer>> adj){
        visited[curr] = true;
        for(int e : adj.get(curr)){
            if(!visited[e]){
                dfsOne(e , visited , st , adj);
            }
        }
        st.push(curr);
    }
    void dfsTwo(int curr , boolean visited[] 
    , ArrayList<ArrayList<Integer>> transpose){
        visited[curr] = true;
        for(int e : transpose.get(curr)){
            if(!visited[e]){
                dfsTwo(e , visited , transpose);
            }
        }
    }
}