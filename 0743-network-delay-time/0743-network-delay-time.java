class Solution {

    public int networkDelayTime(int[][] times, int n, int k) {

        int[] dist = new int[n + 1];

        // Initialize infinity
        Arrays.fill(dist, Integer.MAX_VALUE);

        // Source distance = 0
        dist[k] = 0;

        // Bellman-Ford:-> V-1 iterations
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < times.length; j++) {
                int u = times[j][0];
                int v = times[j][1];
                int wt = times[j][2];

                // Relaxation
                if (dist[u] != Integer.MAX_VALUE &&
                    dist[u] + wt < dist[v]) {
                    dist[v] = dist[u] + wt;
                }
            }
        }

        
        int ans = 0; // Find maximum shortest distance
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }

            ans = Math.max(ans, dist[i]);
        }

        return ans;
    }
}
