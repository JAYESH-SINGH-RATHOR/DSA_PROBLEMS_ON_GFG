class Solution {
  public int minCostPath(int[][] mat) {
    // code here
    int dr[] = {0, 0, 1, -1};
    int dc[] = {-1, 1, 0, 0};
    int n = mat.length;
    int m = mat[0].length;
    int[][] dist = new int[n][m];
    for (int[] row : dist) {
      Arrays.fill(row, Integer.MAX_VALUE);
    }
    Queue<int[]> q = new LinkedList<>();
    boolean visited[][] = new boolean[n][m];
    dist[0][0] = 0;
    q.add(new int[] {0, 0});
    while (!q.isEmpty()) {
      int curr[] = q.remove();
      int r = curr[0];
      int c = curr[1];
      // ab jinka difference minimum hoga o nikalna hai
      for (int x = 0; x < 4; x++) {
        int nr = r + dr[x];
        int nc = c + dc[x];
        if (nr >= 0 && nr < n && nc >= 0 && nc < m) {
          int diff = Math.abs(mat[r][c] - mat[nr][nc]);
          int newcost = Math.max(dist[r][c], diff);
          if (newcost < dist[nr][nc]) {
            dist[nr][nc] = newcost;
            q.add(new int[] {nr, nc});
          }
        }
      }
    }
    return dist[n - 1][m - 1];
  }
}
