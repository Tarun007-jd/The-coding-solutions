class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int best = Integer.MAX_VALUE;

        int[] dist = new int[n];
        int[] parent = new int[n];
        int[] queue = new int[n];

        for (int src = 0; src < n && best > 3; src++) {
            Arrays.fill(dist, -1);
            int head = 0, tail = 0;

            dist[src] = 0;
            parent[src] = -1;
            queue[tail++] = src;

            while (head < tail) {
                int u = queue[head++];

                // No shorter cycle can be found from this source anymore
                if (2 * dist[u] + 1 >= best) break;

                for (int v : adj.get(u)) {
                    if (dist[v] == -1) {
                        dist[v] = dist[u] + 1;
                        parent[v] = u;
                        queue[tail++] = v;
                    } else if (v != parent[u]) {
                        best = Math.min(best, dist[u] + dist[v] + 1);
                    }
                }
            }
        }

        return best == Integer.MAX_VALUE ? -1 : best;
    }
}