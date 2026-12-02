class Solution {
  public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
    // code here
    if (u == v) {
      return 0;
    }
    int n = adj.size();
    boolean visited[] = new boolean[n];
    Queue<Integer> q = new LinkedList<>();
    q.add(u);
    visited[u] = true;
    int count = 0;
    while (!q.isEmpty()) {
      int size = q.size();
      for (int i = 0; i < size; i++) {
        int curr = q.remove();
        if (curr == v) {
          return count;
        }
        for (int e : adj.get(curr)) {
          if (!visited[e]) {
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