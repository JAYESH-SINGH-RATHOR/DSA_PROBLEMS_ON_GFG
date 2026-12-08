class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        int sum = 0;
        int n = adj.size();
        boolean visited[] = new boolean[n];
        PriorityQueue<int[]> pq = new PriorityQueue<>
        ((a , b) -> a[1] - b[1]);
        int dist[] = new int[n + 1];
        Arrays.fill(dist , Integer.MAX_VALUE);
        pq.add(new int[]{0 , 0});
        while(!pq.isEmpty()){
            int curr[] = pq.remove();
            int c = curr[0];
            int wt = curr[1];
            if(visited[c]){
                continue;
            }
            visited[c] = true;
            sum += wt;
            for(ArrayList<Integer> e : adj.get(c)){
                int next = e.get(0);
                int nextwt = e.get(1);
                if(!visited[next]){
                    pq.add(new int[]{next , nextwt});
                }
            }
        }
        return sum;
    }
}