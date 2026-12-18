import java.util.*;

class Solution {
    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                           int src, int dest) {
        int v = adj.size();
        long[] dist = new long[v + 1];
        long INF = Long.MAX_VALUE / 4;
        Arrays.fill(dist, INF);

        // Step 1: Run Dijkstra from dest to find shortest distance from every node to dest
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        dist[dest] = 0;
        pq.offer(new long[]{0, dest});

        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            long d = top[0];
            int u = (int) top[1];
            if (d > dist[u]) continue;

            for (ArrayList<Integer> edge : adj.get(u - 1)) {
                int next = edge.get(0);
                int weight = edge.get(1);
                if (d + weight < dist[next]) {
                    dist[next] = d + weight;
                    pq.offer(new long[]{dist[next], next});
                }
            }
        }

        ArrayList<Integer> path = new ArrayList<>();
        if (dist[src] == INF) {
            path.add(-1);
            return path;
        }

        // Step 2: Reconstruct lexicographically smallest shortest path from src to dest
        int curr = src;
        path.add(curr);
        while (curr != dest) {
            int bestNext = Integer.MAX_VALUE;
            for (ArrayList<Integer> edge : adj.get(curr - 1)) {
                int next = edge.get(0);
                int weight = edge.get(1);
                if (weight + dist[next] == dist[curr] && next < bestNext) {
                    bestNext = next;
                }
            }
            curr = bestNext;
            path.add(curr);
        }

        return path;
    }
}